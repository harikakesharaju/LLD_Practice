package org.practice.TaskManagementSystem.taskStatus;

public class InProgressStatus implements TaskStatus {

    @Override
    public String getStatus() {
        return "In Progress";
    }

    @Override
    public TaskStatus startProgress() {
        return this;
    }

    @Override
    public TaskStatus completeTask() {
        return new DoneStatus();
    }
}