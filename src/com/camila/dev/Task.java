package com.camila.dev;

public class Task {

    private static int taskCounterId = 0;
    private int id;
    private String description;
    private boolean completed;
    private Priority priority;

    public Task(String description, Priority priority) {
        taskCounterId++;
        this.id = taskCounterId;
        this.description = description;
        this.priority = priority;
        this.completed = false;
    }

    public int getId() { return id; }
    public String getDescription() { return description; }
    public boolean isCompleted() { return completed; }
    public Priority getPriority() { return priority; }

    public void setCompleted(boolean completed) { this.completed = completed; }

    @Override
    public String toString() {
        String statusMarker = completed ? "[X]" : "[ ]";
        return id + ". " + statusMarker + " " + description + " (" + priority + ")";
    }
}



