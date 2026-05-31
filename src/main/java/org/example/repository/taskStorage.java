package org.example.repository;

import org.example.entity.Task;

import java.util.ArrayList;

public class taskStorage {
    private final ArrayList<Task> tasks = new ArrayList<Task>();
    private final Task task;

    public taskStorage(Task task) {
        this.task = task;
    }
    public void addTask(){
        tasks.add(task);
    }
    public ArrayList<Task> getTasks() {
        return tasks;
    }
}
