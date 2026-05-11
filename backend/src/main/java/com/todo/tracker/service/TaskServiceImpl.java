package com.todo.tracker.service;

import com.todo.tracker.dto.TaskRequestDto;
import com.todo.tracker.dto.TaskResponseDto;
import com.todo.tracker.entity.Task;
import com.todo.tracker.entity.User;
import com.todo.tracker.exception.ResourceNotFoundException;
import com.todo.tracker.repository.TaskRepository;
import com.todo.tracker.repository.UserRepository;
import com.todo.tracker.security.CurrentUserProvider;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final CurrentUserProvider currentUserProvider;

    public TaskServiceImpl(
            TaskRepository taskRepository, UserRepository userRepository, CurrentUserProvider currentUserProvider) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.currentUserProvider = currentUserProvider;
    }

    @Override
    public TaskResponseDto createTask(TaskRequestDto requestDto) {
        User user = currentUser();
        Task task = Task.builder()
                .user(user)
                .title(requestDto.getTitle())
                .description(requestDto.getDescription())
                .priority(requestDto.getPriority())
                .dueDate(requestDto.getDueDate())
                .completed(requestDto.isCompleted())
                .build();
        Task savedTask = taskRepository.save(task);
        log.info("Task created with id={} for user={}", savedTask.getId(), user.getUsername());
        return mapToResponse(savedTask);
    }

    @Override
    public List<TaskResponseDto> getAllTasks(Boolean completed, String search) {
        User user = currentUser();
        Long userId = user.getId();
        String query = search == null ? "" : search.trim();
        List<Task> tasks;
        if (completed != null && !query.isEmpty()) {
            tasks = taskRepository.findByUser_IdAndCompletedAndTitleContainingIgnoreCase(userId, completed, query);
        } else if (completed != null) {
            tasks = taskRepository.findByUser_IdAndCompleted(userId, completed);
        } else if (!query.isEmpty()) {
            tasks = taskRepository.findByUser_IdAndTitleContainingIgnoreCase(userId, query);
        } else {
            tasks = taskRepository.findByUser_Id(userId);
        }
        log.info(
                "Fetched {} tasks for user={} with completed={} and search='{}'",
                tasks.size(),
                user.getUsername(),
                completed,
                query);
        return tasks.stream().map(this::mapToResponse).toList();
    }

    @Override
    public TaskResponseDto getTaskById(Long id) {
        Task task = findOwnedTask(id);
        return mapToResponse(task);
    }

    @Override
    public TaskResponseDto updateTask(Long id, TaskRequestDto requestDto) {
        Task task = findOwnedTask(id);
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
        Task task = findOwnedTask(id);
        task.setCompleted(true);
        Task updated = taskRepository.save(task);
        log.info("Task marked complete with id={}", updated.getId());
        return mapToResponse(updated);
    }

    @Override
    public void deleteTask(Long id) {
        Task task = findOwnedTask(id);
        taskRepository.delete(task);
        log.info("Task deleted with id={}", id);
    }

    private User currentUser() {
        String username = currentUserProvider.getUsername();
        return userRepository
                .findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
    }

    private Task findOwnedTask(Long id) {
        User user = currentUser();
        return taskRepository
                .findByIdAndUser_Id(id, user.getId())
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
