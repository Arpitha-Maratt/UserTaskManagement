package com.arpitha.UserTaskManagement.scheduler;

import com.arpitha.UserTaskManagement.entity.Task;
import com.arpitha.UserTaskManagement.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class TaskSchedulerService {

    private final TaskRepository repository;

    @Scheduled(fixedRate = 60000)
    public void checkTasks(){

        List<Task> tasks =
                repository.getPendingTasks();

        LocalDateTime now =
                LocalDateTime.now();

        tasks.stream()
                .filter(task ->
                        task.getScheduledTime()
                                .isBefore(now))
                .forEach(task -> {

                    System.out.println(
                            "Task Triggered : "
                                    + task.getTitle());
                });
    }
}