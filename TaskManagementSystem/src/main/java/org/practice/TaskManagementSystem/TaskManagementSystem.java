package org.practice.TaskManagementSystem;

import java.util.ArrayList;
import java.util.List;

import org.practice.TaskManagementSystem.searchStrategy.TaskSearchStrategy;

public class TaskManagementSystem {

    private static final TaskManagementSystem INSTANCE =
            new TaskManagementSystem();
    public List<User> users = new ArrayList<>();

    private final List<Task> tasks = new ArrayList<>();

    private TaskManagementSystem() {
    }

    public static TaskManagementSystem getInstance() {
        return INSTANCE;
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public List<Task> searchTasks(TaskSearchStrategy strategy) {
        return strategy.searchTask(List.copyOf(tasks));
    }

    public List<Task> getAllTasks() {
        return List.copyOf(tasks);
    }
    
    public List<User> getAllUsers() {
		return List.copyOf(users);
	}
}