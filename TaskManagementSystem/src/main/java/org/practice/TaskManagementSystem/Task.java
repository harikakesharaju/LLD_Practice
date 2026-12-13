package org.practice.TaskManagementSystem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.practice.TaskManagementSystem.observer.TaskObserver;
import org.practice.TaskManagementSystem.taskStatus.TaskStatus;
import org.practice.TaskManagementSystem.taskStatus.TodoStatus;

public class Task {

    private final String title;
    private final String desc;
    private final LocalDate dueDate;
    private final TaskPriority pri;
    private final User createdBy;

    private User assignee;

    private TaskStatus status;

    private final List<TaskObserver> observers = new ArrayList<>();

    private Task(Builder builder) {
        this.title = builder.title;
        this.desc = builder.desc;
        this.dueDate = builder.dueDate;
        this.pri = builder.pri;
        this.createdBy = builder.createdBy;

        this.status = new TodoStatus();

        addObserver(createdBy);
    }

    public void startProgress() {
        TaskStatus newStatus = status.startProgress();

        if (newStatus != status) {
            status = newStatus;
            notifyObservers("Task '" + title + "' is now In Progress");
        }
    }

    public void completeTask() {
        TaskStatus newStatus = status.completeTask();

        if (newStatus != status) {
            status = newStatus;
            notifyObservers("Task '" + title + "' has been completed");
        }
    }

    public void assignUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("Assignee cannot be null");
        }

        this.assignee = user;
        addObserver(user);
        notifyObservers("Task '" + title + "' assigned to " + user.getName());
    }

    public void addObserver(TaskObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(TaskObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(String message) {
        for (TaskObserver observer : List.copyOf(observers)) {
            observer.update(message);
        }
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public String getProgress() {
        return status.getStatus();
    }

    public String getPriority() {
        return pri.toString();
    }

    public boolean isCompleted() {
        return status instanceof
                org.practice.TaskManagementSystem.taskStatus.DoneStatus;
    }

    public String getTitle() {
        return title;
    }

    public User getAssignee() {
        return assignee;
    }

    public static class Builder {

        private String title;
        private String desc;
        private LocalDate dueDate;
        private TaskPriority pri;
        private User createdBy;

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder description(String desc) {
            this.desc = desc;
            return this;
        }

        public Builder dueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
            return this;
        }

        public Builder priority(TaskPriority pri) {
            this.pri = pri;
            return this;
        }

        public Builder createdBy(User createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        public Task build() {
            if (title == null || title.isBlank()) {
                throw new IllegalArgumentException("Title is required");
            }

            if (dueDate == null || pri == null || createdBy == null) {
                throw new IllegalArgumentException(
                    "Due date, priority and creator are required"
                );
            }

            return new Task(this);
        }
    }
}