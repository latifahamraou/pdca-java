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

    // Cycle 1 : correction du bug sur liste vide
    public int completionRate() {
        if (tasks.isEmpty()) {
            return 0;
        }
        int done = 0;
        for (Task t : tasks) {
            if (t.isDone()) {
                done++;
            }
        }
        return done * 100 / tasks.size();
    }

    // Cycle 2 : méthode découpée (complexité 13 -> 2)
    public int urgencyScore(Task t, LocalDate today) {
        if (t.isDone()) {
            return 0;
        }
        return priorityPoints(t.getPriority())
                + duePoints(t.getDueDate(), today)
                + categoryPoints(t.getCategory());
    }

    private int priorityPoints(int priority) {
        return (priority >= 2 && priority <= 5) ? priority * 10 : 10;
    }

    private int duePoints(LocalDate dueDate, LocalDate today) {
        if (dueDate == null) {
            return 0;
        }
        long days = ChronoUnit.DAYS.between(today, dueDate);
        if (days < 0) {
            return 40;
        }
        if (days == 0) {
            return 30;
        }
        if (days <= 2) {
            return 20;
        }
        return days <= 7 ? 10 : 0;
    }

    private int categoryPoints(String category) {
        if ("work".equals(category)) {
            return 5;
        }
        return "health".equals(category) ? 8 : 0;
    }

    // Cycle 2 : duplication supprimée, un seul format paramétré
    public String exportCsv() {
        return export(";");
    }

    public String exportText() {
        return export(" - ");
    }

    private String export(String separator) {
        StringBuilder sb = new StringBuilder();
        for (Task t : tasks) {
            sb.append(t.getTitle()).append(separator)
                    .append(t.getPriority()).append(separator)
                    .append(t.isDone() ? "done" : "todo").append("\n");
        }
        return sb.toString();
    }
}