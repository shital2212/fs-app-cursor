package com.todo.tracker.config;

import com.todo.tracker.entity.Priority;
import com.todo.tracker.entity.Task;
import com.todo.tracker.entity.User;
import com.todo.tracker.repository.TaskRepository;
import com.todo.tracker.repository.UserRepository;
import java.time.LocalDate;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(
            TaskRepository taskRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return;
        }
        User demo = userRepository.save(User.builder()
                .username("demo")
                .password(passwordEncoder.encode("demo12345"))
                .build());
        List<Task> demoTasks = List.of(
                Task.builder()
                        .user(demo)
                        .title("Prepare sprint board")
                        .description("Organize stories and assign priorities for current sprint")
                        .priority(Priority.HIGH)
                        .dueDate(LocalDate.now().plusDays(2))
                        .completed(false)
                        .build(),
                Task.builder()
                        .user(demo)
                        .title("Write API integration tests")
                        .description("Cover key task CRUD and completion flow")
                        .priority(Priority.MEDIUM)
                        .dueDate(LocalDate.now().plusDays(4))
                        .completed(false)
                        .build(),
                Task.builder()
                        .user(demo)
                        .title("Cleanup project docs")
                        .description("Refresh README with setup and deployment instructions")
                        .priority(Priority.LOW)
                        .dueDate(LocalDate.now().plusDays(7))
                        .completed(true)
                        .build());
        taskRepository.saveAll(demoTasks);
        log.info("Seeded user '{}' and {} sample tasks", demo.getUsername(), demoTasks.size());
    }
}
