package se.uvvgrupp1.kanban;

import java.util.ArrayList;
import java.util.List;

/**
 * Stores the tasks on a Kanban board and groups them by their current status.
 */
public class KanbanBoard {
    private final List<Task> tasks = new ArrayList<>();

    /**
     * Adds a task to the end of the board's task list.
     *
     * @param task the task to add
     */
    public void addTask(Task task) {
        tasks.add(task);
    }



    /**
     * Used by KanbanCLI when reloading the board from the task list.
     */
    public void clear(){
        tasks.clear();
    }





    /**
     * Returns the tasks that currently have the specified status.
     *
     * @param status the status to filter by
     * @return an unmodifiable list of matching tasks in insertion order,
     * or an empty list if no tasks match
     */
    public List<Task> getTaskByStatus(Status status) {
        return tasks.stream().filter(task -> task.getStatus() == status).toList();
    }

    /**
     * Formats the board as one ASCII box per status, stacked vertically.
     * Each box expands to fit its longest task row.
     *
     * @return the formatted board text
     */
    public String formatBoard() {
        String newline = System.lineSeparator();
        StringBuilder board = new StringBuilder();

        for (Status status : Status.values()) {
            List<String> rows = new ArrayList<>();

            for (Task task : getTaskByStatus(status)) {
                rows.add("[" + task.getId() + "] " + task.getTitle());
            }

            if (rows.isEmpty()) {
                rows.add("(No assignments)");
            }

            String heading = status.name();
            int width = Math.max(24, heading.length());

            for (String row : rows) {
                width = Math.max(width, row.length());
            }

            String border = "+" + "-".repeat(width + 2) + "+";
            String rowFormat = "| %-" + width + "s |";

            board.append(border).append(newline);
            board.append(String.format(rowFormat, heading)).append(newline);
            board.append(border).append(newline);

            for (String row : rows) {
                board.append(String.format(rowFormat, row)).append(newline);
            }

            board.append(border).append(newline).append(newline);
        }

        return board.toString();
    }
}