package com.todo.tracker.service;

import com.todo.tracker.dto.TaskRequestDto;
import com.todo.tracker.dto.TaskResponseDto;
import java.util.List;

public interface TaskService {
    TaskResponseDto createTask(TaskRequestDto requestDto);

    List<TaskResponseDto> getAllTasks(Boolean completed, String search);

    TaskResponseDto getTaskById(Long id);

    TaskResponseDto updateTask(Long id, TaskRequestDto requestDto);

    TaskResponseDto markCompleted(Long id);

    void deleteTask(Long id);
}
