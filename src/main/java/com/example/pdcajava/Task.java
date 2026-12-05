package com.example.pdcajava;


import java.time.LocalDate;

public class Task {
    private final String title;
    private final int priority;        // de 1 (faible) à 5 (critique)
    private final LocalDate dueDate;   // peut être null
    private final String category;
    private boolean done;

    public Task(String title, int priority, LocalDate dueDate, String category) {
        this.title = title;
        this.priority = priority;
        this.dueDate = dueDate;
        this.category = category;
    }

    public String getTitle() { return title; }
    public int getPriority() { return priority; }
    public LocalDate getDueDate() { return dueDate; }
    public String getCategory() { return category; }
    public boolean isDone() { return done; }
    public void setDone(boolean done) { this.done = done; }
}