package com.pao.laboratory03.bonus;

import java.util.*;
import java.util.stream.Collectors;

public class TaskService {

    private static TaskService instance;

    private final Map<String, Task> tasksById;
    private final Map<Priority, List<Task>> tasksByPriority;
    private final List<String> auditLog;
    private int taskCounter;

    private TaskService() {
        tasksById = new LinkedHashMap<>();
        tasksByPriority = new LinkedHashMap<>();
        auditLog = new ArrayList<>();
        taskCounter = 0;

        for (Priority priority : Priority.values()) {
            tasksByPriority.put(priority, new ArrayList<>());
        }
    }

    public static TaskService getInstance() {
        if (instance == null) {
            instance = new TaskService();
        }
        return instance;
    }

    public Task addTask(String title, Priority priority) {
        taskCounter++;
        String id = String.format("T%03d", taskCounter);

        if (tasksById.containsKey(id)) {
            throw new DuplicateTaskException(id);
        }

        Task task = new Task(id, title, priority);
        tasksById.put(id, task);
        tasksByPriority.get(priority).add(task);

        auditLog.add("[ADD] " + id + ": '" + title + "' (" + priority + ")");
        return task;
    }

    public void assignTask(String taskId, String assignee) {
        if (!tasksById.containsKey(taskId)) {
            throw new TaskNotFoundException(taskId);
        }

        Task task = tasksById.get(taskId);
        task.setAssignee(assignee);

        auditLog.add("[ASSIGN] " + taskId + " → " + assignee);
    }

    public void changeStatus(String taskId, Status newStatus) {
        if (!tasksById.containsKey(taskId)) {
            throw new TaskNotFoundException(taskId);
        }

        Task task = tasksById.get(taskId);
        Status currentStatus = task.getStatus();

        if (!currentStatus.canTransitionTo(newStatus)) {
            throw new InvalidTransitionException(currentStatus, newStatus);
        }

        task.setStatus(newStatus);
        auditLog.add("[STATUS] " + taskId + ": " + currentStatus + " → " + newStatus);
    }

    public List<Task> getTasksByPriority(Priority priority) {
        return tasksByPriority.getOrDefault(priority, new ArrayList<>());
    }

    public Map<Status, Long> getStatusSummary() {
        Map<Status, Long> summary = new LinkedHashMap<>();

        for (Status status : Status.values()) {
            summary.put(status, 0L);
        }

        for (Task task : tasksById.values()) {
            summary.put(task.getStatus(), summary.get(task.getStatus()) + 1);
        }

        return summary;
    }

    public List<Task> getUnassignedTasks() {
        return tasksById.values().stream()
                .filter(task -> task.getAssignee() == null)
                .collect(Collectors.toList());
    }

    public void printAuditLog() {
        auditLog.forEach(System.out::println);
    }

    public double getTotalUrgencyScore(int baseDays) {
        return tasksById.values().stream()
                .filter(task -> task.getStatus() != Status.DONE && task.getStatus() != Status.CANCELLED)
                .mapToDouble(task -> task.getPriority().calculateScore(baseDays))
                .sum();
    }
}