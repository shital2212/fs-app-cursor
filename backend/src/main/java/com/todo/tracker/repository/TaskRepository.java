package com.todo.tracker.repository;

import com.todo.tracker.entity.Task;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByCompleted(boolean completed);

    List<Task> findByTitleContainingIgnoreCase(String title);

    List<Task> findByCompletedAndTitleContainingIgnoreCase(boolean completed, String title);
}
