package com.example.todolist;

import java.io.Serializable;
import java.util.UUID;

public class Subtask implements Serializable {
    private String id;
    private String title;
    private boolean isCompleted;

    public Subtask(String title) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.isCompleted = false;
    }

    public Subtask(String id, String title, boolean isCompleted) {
        this.id = id;
        this.title = title;
        this.isCompleted = isCompleted;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public boolean isCompleted() { return isCompleted; }

    public void setTitle(String title) { this.title = title; }
    public void setCompleted(boolean completed) { isCompleted = completed; }
}
