package com.example.pdcajava;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private final List<Task> tasks = new ArrayList<>();

    public void add(Task task) {
        tasks.add(task);
    }

    public List<Task> list() {
        return new ArrayList<>(tasks);
    }

    public boolean complete(String title) {
        for (Task t : tasks) {
            if (t.getTitle().equals(title)) {
                t.setDone(true);
                return true;
            }
        }
        return false;
    }

    // BUG : division par zéro si la liste est vide
    public int completionRate() {
        if (tasks.isEmpty()) {
            return 0;
        }
        int done = 0;
        for (Task t : tasks) {
            if (t.isDone()) { done++; }
        }
        return done * 100 / tasks.size();
    }

    // DÉFAUT : complexité cyclomatique trop élevée (13)
    public int urgencyScore(Task t, LocalDate today) {
        if (t.isDone()) { return 0; }
        int score = 0;
        if (t.getPriority() == 5) { score += 50; }
        else if (t.getPriority() == 4) { score += 40; }
        else if (t.getPriority() == 3) { score += 30; }
        else if (t.getPriority() == 2) { score += 20; }
        else { score += 10; }
        if (t.getDueDate() != null) {
            long days = ChronoUnit.DAYS.between(today, t.getDueDate());
            if (days < 0) { score += 40; }
            else if (days == 0) { score += 30; }
            else if (days <= 2) { score += 20; }
            else if (days <= 7) { score += 10; }
        }
        if ("work".equals(t.getCategory())) { score += 5; }
        else if ("health".equals(t.getCategory())) { score += 8; }
        return score;
    }

    // DÉFAUT : code dupliqué entre exportCsv et exportText
    public String exportCsv() {
        StringBuilder sb = new StringBuilder();
        for (Task t : tasks) {
            sb.append(t.getTitle()).append(";")
                    .append(t.getPriority()).append(";")
                    .append(t.isDone() ? "done" : "todo").append("\n");
        }
        return sb.toString();
    }

    public String exportText() {
        StringBuilder sb = new StringBuilder();
        for (Task t : tasks) {
            sb.append(t.getTitle()).append(" - ")
                    .append(t.getPriority()).append(" - ")
                    .append(t.isDone() ? "done" : "todo").append("\n");
        }
        return sb.toString();
    }
}
