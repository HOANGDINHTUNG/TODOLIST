package com.example.todolist;

import java.io.Serializable;

public class Task implements Serializable {
    public enum Priority { LOW, MEDIUM, HIGH }
    
    private String id;
    private String title;
    private String time;
    private String priority;
    private int priorityColor;
    private int progress;
    private String description;
    private String startDate;
    private String endDate;
    private int attachmentCount;

    // Advanced Pro Fields
    private Long dueDate;
    private Long completedAt;
    private Priority priorityEnum;
    private String category;
    
    // VIP Fields
    private java.util.List<Subtask> subtasks;
    private Long reminderTime;

    public Task(String title, String time, String priorityStr, int priorityColor) {
        this.id = String.valueOf(System.nanoTime());
        this.title = title;
        this.time = time;
        this.priority = priorityStr;
        this.priorityColor = priorityColor;
        this.progress = 0;
        this.description = "Bản mô tả công việc sẽ hiển thị chi tiết tại đây...";
        this.startDate = "12/10/2023";
        this.endDate = "25/10/2023";
        this.attachmentCount = 0;
        
        // Defaults
        this.category = "Work";
        this.priorityEnum = Priority.MEDIUM;
        this.dueDate = System.currentTimeMillis() + 86400000L; // +1 day
        this.completedAt = null;
        
        // VIP Defaults
        this.subtasks = new java.util.ArrayList<>();
        this.reminderTime = null;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getTime() { return time; }
    public String getPriority() { return priority; }
    public int getPriorityColor() { return priorityColor; }
    public int getProgress() { return progress; }
    
    public void setProgress(int progress) { 
        this.progress = progress; 
        if (progress == 100) {
            this.completedAt = System.currentTimeMillis();
        } else {
            this.completedAt = null;
        }
    }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public int getAttachmentCount() { return attachmentCount; }

    public Long getDueDate() { return dueDate; }
    public void setDueDate(Long dueDate) { this.dueDate = dueDate; }

    public Long getCompletedAt() { return completedAt; }

    public Priority getPriorityEnum() { return priorityEnum; }
    public void setPriorityEnum(Priority priorityEnum) { this.priorityEnum = priorityEnum; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public java.util.List<Subtask> getSubtasks() { return subtasks; }
    public void setSubtasks(java.util.List<Subtask> subtasks) { this.subtasks = subtasks; }
    
    public Long getReminderTime() { return reminderTime; }
    public void setReminderTime(Long reminderTime) { this.reminderTime = reminderTime; }
}