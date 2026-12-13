package org.practice.TaskManagementSystem;

import java.time.LocalDate;
import java.util.List;

import org.practice.TaskManagementSystem.searchStrategy.SearchByDueDateStrategy;
import org.practice.TaskManagementSystem.searchStrategy.TaskSearchStrategy;

/**
 * Hello world!
 *
 */
public class App {

	public static void main(String[] args) {

		TaskManagementSystem system = TaskManagementSystem.getInstance();

		User creator = new User("Harika", "harika@gmail.com");

		User developer = new User("Rahul", "rahul@gmail.com");

		Task task = new Task.Builder().title("Implement Authentication").description("Implement JWT authentication")
				.dueDate(LocalDate.now().plusDays(2)).priority(TaskPriority.HIGH).createdBy(creator).build();

		system.addTask(task);
		task.assignUser(developer);
		task.startProgress();
		System.out.println("Current status: " + task.getProgress());
		task.completeTask();
		System.out.println("Current status: " + task.getProgress());
		TaskSearchStrategy strategy = new SearchByDueDateStrategy();
		List<Task> overdueTasks = system.searchTasks(strategy);
		System.out.println("Overdue tasks: " + overdueTasks.size());
	}
}