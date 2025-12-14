package com.example.Task.Manager.dto;

import lombok.Data;

@Data
public class TaskInputDto
{
    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    private String Title;
    private String Description;
    private boolean completed = false;

}
