package com.todo.tracker.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.todo.tracker.dto.TaskRequestDto;
import com.todo.tracker.entity.Priority;
import com.todo.tracker.entity.Task;
import com.todo.tracker.entity.User;
import com.todo.tracker.exception.ResourceNotFoundException;
import com.todo.tracker.repository.TaskRepository;
import com.todo.tracker.repository.UserRepository;
import com.todo.tracker.security.CurrentUserProvider;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TaskServiceImplTest {

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private CurrentUserProvider currentUserProvider;

    @InjectMocks
    private TaskServiceImpl taskService;

    private Task sampleTask;
    private User demoUser;

    @BeforeEach
    void setUp() {
        demoUser = User.builder()
                .id(1L)
                .username("demo")
                .password("encoded")
                .build();
        sampleTask = Task.builder()
                .id(1L)
                .user(demoUser)
                .title("Sample")
                .description("Sample task")
                .priority(Priority.HIGH)
                .dueDate(LocalDate.now().plusDays(1))
                .completed(false)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        when(currentUserProvider.getUsername()).thenReturn("demo");
        when(userRepository.findByUsername("demo")).thenReturn(Optional.of(demoUser));
    }

    @Test
    void createTask_shouldReturnCreatedTask() {
        TaskRequestDto request = TaskRequestDto.builder()
                .title("New")
                .description("New task")
                .priority(Priority.MEDIUM)
                .dueDate(LocalDate.now().plusDays(3))
                .completed(false)
                .build();

        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> {
            Task task = invocation.getArgument(0);
            task.setId(2L);
            task.setCreatedAt(LocalDateTime.now());
            task.setUpdatedAt(LocalDateTime.now());
            return task;
        });

        var response = taskService.createTask(request);

        assertEquals("New", response.getTitle());
        assertEquals(Priority.MEDIUM, response.getPriority());
        verify(taskRepository).save(any(Task.class));
    }

    @Test
    void getTaskById_whenMissing_shouldThrowException() {
        when(taskRepository.findByIdAndUser_Id(100L, 1L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> taskService.getTaskById(100L));
    }

    @Test
    void markCompleted_shouldSetCompletedTrue() {
        when(taskRepository.findByIdAndUser_Id(1L, 1L)).thenReturn(Optional.of(sampleTask));
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        var result = taskService.markCompleted(1L);

        assertEquals(true, result.isCompleted());
    }
}
