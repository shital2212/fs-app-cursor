package com.todo.tracker.repository;

import com.todo.tracker.entity.Task;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUser_Id(Long userId);

    List<Task> findByUser_IdAndCompleted(Long userId, boolean completed);

    List<Task> findByUser_IdAndTitleContainingIgnoreCase(Long userId, String title);

    List<Task> findByUser_IdAndCompletedAndTitleContainingIgnoreCase(Long userId, boolean completed, String title);

    Optional<Task> findByIdAndUser_Id(Long id, Long userId);
}
