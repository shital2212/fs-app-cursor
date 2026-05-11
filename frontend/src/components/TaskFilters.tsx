type TaskFiltersProps = {
  statusFilter: string;
  searchText: string;
  onStatusFilterChange: (value: string) => void;
  onSearchTextChange: (value: string) => void;
};

function TaskFilters({
  statusFilter,
  searchText,
  onStatusFilterChange,
  onSearchTextChange,
}: TaskFiltersProps) {
  return (
    <div className="card filters">
      <input
        type="text"
        placeholder="Search by title..."
        value={searchText}
        onChange={(event) => onSearchTextChange(event.target.value)}
      />
      <select value={statusFilter} onChange={(event) => onStatusFilterChange(event.target.value)}>
        <option value="all">All</option>
        <option value="true">Completed</option>
        <option value="false">Pending</option>
      </select>
    </div>
  );
}

export default TaskFilters;
