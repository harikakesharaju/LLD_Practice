package org.practice.TaskManagementSystem.taskStatus;

public class DoneStatus implements TaskStatus {

    @Override
    public String getStatus() {
        return "Done";
    }

    @Override
    public TaskStatus startProgress() {
        return this;
    }

    @Override
    public TaskStatus completeTask() {
        return this;
    }
}