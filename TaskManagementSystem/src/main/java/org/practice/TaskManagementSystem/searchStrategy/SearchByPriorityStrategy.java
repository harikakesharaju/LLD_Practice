package org.practice.TaskManagementSystem.searchStrategy;

import java.util.List;

import org.practice.TaskManagementSystem.Task;

public class SearchByPriorityStrategy implements TaskSearchStrategy {

	@Override
	public List<Task> searchTask(List<Task> tasks) {
		System.out.println("Searching task by priority");
		return tasks.stream().filter(t->t.getPriority().equals("High") && !t.isCompleted()).toList();
	}

}
