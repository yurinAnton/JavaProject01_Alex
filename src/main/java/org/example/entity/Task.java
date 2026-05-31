package org.example.entity;

import java.util.Date;

public class Task {
    Integer id;
    String title;
    String description;
    Date daedline;
    Enum status;
    Enum priority;

    public Task() {};
    public Task(Integer id, String title, String description, Date daedline, Enum status, Enum priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.daedline = daedline;
        this.status = status;
        this.priority = priority;
    }

    public Integer getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public Date getDaedline() {
        return daedline;
    }
    public void setDaedline(Date daedline) {
        this.daedline = daedline;
    }
    public Enum getStatus() {
        return status;
    }
    public void setStatus(Enum status) {
        this.status = status;
    }
    public Enum getPriority() {
        return priority;
    }
    public void setPriority(Enum priority) {
        this.priority = priority;
    }
}
