package org.practice.TaskManagementSystem.searchStrategy;

import java.time.LocalDate;
import java.util.List;

import org.practice.TaskManagementSystem.Task;

public class SearchByDueDateStrategy implements TaskSearchStrategy {

    @Override
    public List<Task> searchTask(List<Task> tasks) {

        LocalDate today = LocalDate.now();
        return tasks.stream()
                .filter(task ->
                    task.getDueDate().isBefore(today)
                    && !task.isCompleted()
                )
                .toList();
    }
}