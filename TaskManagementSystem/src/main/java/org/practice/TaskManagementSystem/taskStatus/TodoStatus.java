package org.practice.TaskManagementSystem.taskStatus;

public class TodoStatus implements TaskStatus {

    @Override
    public String getStatus() {
        return "Todo";
    }

    @Override
    public TaskStatus startProgress() {
        return new InProgressStatus();
    }

    @Override
    public TaskStatus completeTask() {
        throw new IllegalStateException(
            "A task must be in progress before completion"
        );
    }
}
