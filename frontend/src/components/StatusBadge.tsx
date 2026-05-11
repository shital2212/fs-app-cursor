type StatusBadgeProps = {
  completed: boolean;
};

function StatusBadge({ completed }: StatusBadgeProps) {
  return (
    <span className={`status-badge ${completed ? "done" : "pending"}`}>
      {completed ? "Completed" : "Pending"}
    </span>
  );
}

export default StatusBadge;
