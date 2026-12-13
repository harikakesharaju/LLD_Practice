package org.practice.TaskManagementSystem.searchStrategy;

import java.util.List;

import org.practice.TaskManagementSystem.Task;

public interface TaskSearchStrategy {
	
	List<Task> searchTask(List<Task> tasks);
}
