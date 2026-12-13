package org.practice.TaskManagementSystem.taskStatus;

public interface TaskStatus {

    String getStatus();

    TaskStatus startProgress();

    TaskStatus completeTask();
}