import { useEffect, useState, type ChangeEvent, type FormEvent } from "react";
import type { Task, TaskFormData } from "../types/task";

const initialState: TaskFormData = {
  title: "",
  description: "",
  priority: "MEDIUM",
  dueDate: "",
  completed: false,
};

type TaskFormProps = {
  selectedTask: Task | null;
  onSubmit: (data: TaskFormData, id?: number) => Promise<void>;
  onCancelEdit: () => void;
};

function TaskForm({ selectedTask, onSubmit, onCancelEdit }: TaskFormProps) {
  const [formData, setFormData] = useState<TaskFormData>(initialState);
  const [saving, setSaving] = useState(false);

  useEffect(() => {
    if (selectedTask) {
      setFormData({
        title: selectedTask.title,
        description: selectedTask.description,
        priority: selectedTask.priority,
        dueDate: selectedTask.dueDate,
        completed: selectedTask.completed,
      });
    } else {
      setFormData(initialState);
    }
  }, [selectedTask]);

  const handleChange = (event: ChangeEvent<HTMLInputElement | HTMLTextAreaElement | HTMLSelectElement>) => {
    const { name, value, type, checked } = event.target as HTMLInputElement;
    setFormData((prev) => ({
      ...prev,
      [name]: type === "checkbox" ? checked : value,
    }));
  };

  const handleSubmit = async (event: FormEvent) => {
    event.preventDefault();
    setSaving(true);
    await onSubmit(formData, selectedTask?.id);
    setSaving(false);
    if (!selectedTask) {
      setFormData(initialState);
    }
  };

  return (
    <form className="card form" onSubmit={handleSubmit}>
      <h2>{selectedTask ? "Edit Task" : "Create Task"}</h2>
      <label>
        Title
        <input name="title" value={formData.title} onChange={handleChange} required maxLength={120} />
      </label>
      <label>
        Description
        <textarea name="description" value={formData.description} onChange={handleChange} required maxLength={500} />
      </label>
      <div className="form-row">
        <label>
          Priority
          <select name="priority" value={formData.priority} onChange={handleChange}>
            <option value="LOW">LOW</option>
            <option value="MEDIUM">MEDIUM</option>
            <option value="HIGH">HIGH</option>
          </select>
        </label>
        <label>
          Due Date
          <input name="dueDate" type="date" value={formData.dueDate} onChange={handleChange} required />
        </label>
      </div>
      {selectedTask && (
        <label className="checkbox-row">
          <input
            name="completed"
            type="checkbox"
            checked={formData.completed}
            onChange={handleChange}
          />
          Completed
        </label>
      )}
      <div className="button-row">
        <button type="submit" className="primary" disabled={saving}>
          {saving ? "Saving..." : selectedTask ? "Update Task" : "Create Task"}
        </button>
        {selectedTask && (
          <button type="button" onClick={onCancelEdit}>
            Cancel
          </button>
        )}
      </div>
    </form>
  );
}

export default TaskForm;
