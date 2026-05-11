import type { Task } from "../types/task";
import StatusBadge from "./StatusBadge";

type TaskDetailsModalProps = {
  task: Task | null;
  onClose: () => void;
};

function TaskDetailsModal({ task, onClose }: TaskDetailsModalProps) {
  if (!task) return null;

  return (
    <div className="modal-overlay" onClick={onClose}>
      <div className="modal card" onClick={(event) => event.stopPropagation()}>
        <h2>{task.title}</h2>
        <StatusBadge completed={task.completed} />
        <p>{task.description}</p>
        <div className="task-meta">
          <span>Priority: {task.priority}</span>
          <span>Due Date: {task.dueDate}</span>
          <span>Created: {new Date(task.createdAt).toLocaleString()}</span>
          <span>Updated: {new Date(task.updatedAt).toLocaleString()}</span>
        </div>
        <button onClick={onClose}>Close</button>
      </div>
    </div>
  );
}

export default TaskDetailsModal;
