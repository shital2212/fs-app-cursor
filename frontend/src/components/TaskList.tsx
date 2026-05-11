import type { Task } from "../types/task";
import StatusBadge from "./StatusBadge";

type TaskListProps = {
  tasks: Task[];
  loading: boolean;
  onEdit: (task: Task) => void;
  onDelete: (id: number) => void;
  onComplete: (id: number) => void;
  onView: (id: number) => void;
};

function TaskList({ tasks, loading, onEdit, onDelete, onComplete, onView }: TaskListProps) {
  if (loading) {
    return <div className="card loading">Loading tasks...</div>;
  }

  if (tasks.length === 0) {
    return <div className="card empty">No tasks found for current filters.</div>;
  }

  return (
    <div className="task-grid">
      {tasks.map((task) => (
        <article key={task.id} className="card task-card">
          <div className="task-header">
            <h3>{task.title}</h3>
            <StatusBadge completed={task.completed} />
          </div>
          <p>{task.description}</p>
          <div className="task-meta">
            <span className={`priority ${task.priority.toLowerCase()}`}>{task.priority}</span>
            <span>Due: {task.dueDate}</span>
          </div>
          <div className="button-row">
            <button onClick={() => onView(task.id)}>View</button>
            <button onClick={() => onEdit(task)}>Edit</button>
            <button onClick={() => onDelete(task.id)} className="danger">
              Delete
            </button>
            {!task.completed && (
              <button onClick={() => onComplete(task.id)} className="success">
                Complete
              </button>
            )}
          </div>
        </article>
      ))}
    </div>
  );
}

export default TaskList;
