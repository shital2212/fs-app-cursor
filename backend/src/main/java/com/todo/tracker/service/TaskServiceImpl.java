package com.todo.tracker.service;

import com.todo.tracker.dto.TaskRequestDto;
import com.todo.tracker.dto.TaskResponseDto;
import com.todo.tracker.entity.Task;
import com.todo.tracker.exception.ResourceNotFoundException;
import com.todo.tracker.repository.TaskRepository;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public TaskResponseDto createTask(TaskRequestDto requestDto) {
        Task task = Task.builder()
                .title(requestDto.getTitle())
                .description(requestDto.getDescription())
                .priority(requestDto.getPriority())
                .dueDate(requestDto.getDueDate())
                .completed(requestDto.isCompleted())
                .build();
        Task savedTask = taskRepository.save(task);
        log.info("Task created with id={}", savedTask.getId());
        return mapToResponse(savedTask);
    }

    @Override
    public List<TaskResponseDto> getAllTasks(Boolean completed, String search) {
        String query = search == null ? "" : search.trim();
        List<Task> tasks;
        if (completed != null && !query.isEmpty()) {
            tasks = taskRepository.findByCompletedAndTitleContainingIgnoreCase(completed, query);
        } else if (completed != null) {
            tasks = taskRepository.findByCompleted(completed);
        } else if (!query.isEmpty()) {
            tasks = taskRepository.findByTitleContainingIgnoreCase(query);
        } else {
            tasks = taskRepository.findAll();
        }
        log.info("Fetched {} tasks with completed={} and search='{}'", tasks.size(), completed, query);
        return tasks.stream().map(this::mapToResponse).toList();
    }

    @Override
    public TaskResponseDto getTaskById(Long id) {
        Task task = findById(id);
        return mapToResponse(task);
    }

    @Override
    public TaskResponseDto updateTask(Long id, TaskRequestDto requestDto) {
        Task task = findById(id);
        task.setTitle(requestDto.getTitle());
        task.setDescription(requestDto.getDescription());
        task.setPriority(requestDto.getPriority());
        task.setDueDate(requestDto.getDueDate());
        task.setCompleted(requestDto.isCompleted());
        Task updated = taskRepository.save(task);
        log.info("Task updated with id={}", updated.getId());
        return mapToResponse(updated);
    }

    @Override
    public TaskResponseDto markCompleted(Long id) {
        Task task = findById(id);
        task.setCompleted(true);
        Task updated = taskRepository.save(task);
        log.info("Task marked complete with id={}", updated.getId());
        return mapToResponse(updated);
    }

    @Override
    public void deleteTask(Long id) {
        Task task = findById(id);
        taskRepository.delete(task);
        log.info("Task deleted with id={}", id);
    }

    private Task findById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
    }

    private TaskResponseDto mapToResponse(Task task) {
        return TaskResponseDto.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .priority(task.getPriority())
                .dueDate(task.getDueDate())
                .completed(task.isCompleted())
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .build();
    }
}
