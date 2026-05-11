package com.todo.tracker.config;

import com.todo.tracker.entity.Priority;
import com.todo.tracker.entity.Task;
import com.todo.tracker.repository.TaskRepository;
import java.time.LocalDate;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final TaskRepository taskRepository;

    public DataSeeder(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public void run(String... args) {
        if (taskRepository.count() > 0) {
            return;
        }
        List<Task> demoTasks = List.of(
                Task.builder()
                        .title("Prepare sprint board")
                        .description("Organize stories and assign priorities for current sprint")
                        .priority(Priority.HIGH)
                        .dueDate(LocalDate.now().plusDays(2))
                        .completed(false)
                        .build(),
                Task.builder()
                        .title("Write API integration tests")
                        .description("Cover key task CRUD and completion flow")
                        .priority(Priority.MEDIUM)
                        .dueDate(LocalDate.now().plusDays(4))
                        .completed(false)
                        .build(),
                Task.builder()
                        .title("Cleanup project docs")
                        .description("Refresh README with setup and deployment instructions")
                        .priority(Priority.LOW)
                        .dueDate(LocalDate.now().plusDays(7))
                        .completed(true)
                        .build());
        taskRepository.saveAll(demoTasks);
        log.info("Inserted sample task data: {}", demoTasks.size());
    }
}
