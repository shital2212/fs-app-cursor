import { useCallback, useEffect, useState } from "react";
import { toast } from "react-toastify";
import { taskApi } from "../api/taskApi";
import TaskDetailsModal from "../components/TaskDetailsModal";
import TaskFilters from "../components/TaskFilters";
import TaskForm from "../components/TaskForm";
import TaskList from "../components/TaskList";
import type { Task, TaskFormData } from "../types/task";

type DashboardProps = {
  username: string;
  onLogout: () => void;
};

function Dashboard({ username, onLogout }: DashboardProps) {
  const [tasks, setTasks] = useState<Task[]>([]);
  const [loading, setLoading] = useState(false);
  const [statusFilter, setStatusFilter] = useState("all");
  const [searchText, setSearchText] = useState("");
  const [selectedTask, setSelectedTask] = useState<Task | null>(null);
  const [detailTask, setDetailTask] = useState<Task | null>(null);

  const loadTasks = useCallback(async () => {
    setLoading(true);
    try {
      const data = await taskApi.getTasks(statusFilter, searchText.trim());
      setTasks(data);
    } catch (error) {
      toast.error("Failed to load tasks");
    } finally {
      setLoading(false);
    }
  }, [searchText, statusFilter]);

  useEffect(() => {
    void loadTasks();
  }, [loadTasks]);

  const handleSubmit = async (data: TaskFormData, id?: number) => {
    try {
      if (id) {
        await taskApi.updateTask(id, data);
        toast.success("Task updated");
      } else {
        await taskApi.createTask(data);
        toast.success("Task created");
      }
      setSelectedTask(null);
      await loadTasks();
    } catch (error) {
      toast.error("Task save failed");
    }
  };

  const handleDelete = async (id: number) => {
    try {
      await taskApi.deleteTask(id);
      toast.success("Task deleted");
      await loadTasks();
    } catch (error) {
      toast.error("Delete failed");
    }
  };

  const handleComplete = async (id: number) => {
    try {
      await taskApi.completeTask(id);
      toast.success("Task marked as completed");
      await loadTasks();
    } catch (error) {
      toast.error("Unable to mark completed");
    }
  };

  const handleView = async (id: number) => {
    try {
      const task = await taskApi.getTask(id);
      setDetailTask(task);
    } catch (error) {
      toast.error("Failed to fetch task details");
    }
  };

  return (
    <main className="container">
      <header className="header header-with-actions">
        <div>
          <h1>To-Do Task Tracker</h1>
          <p>Track priorities, due dates, and completion status.</p>
        </div>
        <div className="header-actions">
          <span className="muted">Signed in as {username}</span>
          <button type="button" onClick={onLogout}>
            Sign out
          </button>
        </div>
      </header>
      <TaskForm selectedTask={selectedTask} onSubmit={handleSubmit} onCancelEdit={() => setSelectedTask(null)} />
      <TaskFilters
        statusFilter={statusFilter}
        searchText={searchText}
        onStatusFilterChange={setStatusFilter}
        onSearchTextChange={setSearchText}
      />
      <TaskList
        tasks={tasks}
        loading={loading}
        onEdit={setSelectedTask}
        onDelete={handleDelete}
        onComplete={handleComplete}
        onView={handleView}
      />
      <TaskDetailsModal task={detailTask} onClose={() => setDetailTask(null)} />
    </main>
  );
}

export default Dashboard;
