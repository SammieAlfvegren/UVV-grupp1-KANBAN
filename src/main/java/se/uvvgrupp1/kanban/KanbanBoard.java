package se.uvvgrupp1.kanban;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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

    public List<Task> getTasks() {
        return List.copyOf(tasks);
    }

    /**
     * Used by KanbanCLI when reloading the board from the task list.
     */
    public void clear(){
        tasks.clear();
    }

    public Optional<Task> findTaskById(int id) {
        return tasks.stream().filter(task -> task.getId() == id).findFirst();
    }

    /**
     * Removes all tasks with the specified ID.
     *
     * @param id the ID of the task to remove
     * @return {@code true} if at least one task was removed,
     * or {@code false} if no task had that ID
     */
    public boolean removeTaskById(int id) {
        return tasks.removeIf(task -> task.getId() == id);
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
     * Formats the board as one ASCII box per status.
     *
     * @return the formatted board text
     */
    public String formatBoard() {

        String newline = System.lineSeparator();

        int width = 24;

        List<String> todo = new ArrayList<>();
        List<String> inProgress = new ArrayList<>();
        List<String> done = new ArrayList<>();

        for (Task task : getTaskByStatus(Status.TODO)) {
            todo.add("[" + task.getId() + "] " + task.getTitle());
        }

        for (Task task : getTaskByStatus(Status.IN_PROGRESS)) {
            inProgress.add("[" + task.getId() + "] " + task.getTitle());
        }

        for (Task task : getTaskByStatus(Status.DONE)) {
            done.add("[" + task.getId() + "] " + task.getTitle());
        }

        if (todo.isEmpty()) {
            todo.add("(No assignments)");
        }

        if (inProgress.isEmpty()) {
            inProgress.add("(No assignments)");
        }

        if (done.isEmpty()) {
            done.add("(No assignments)");
        }

        int maxRows = Math.max(
                todo.size(),
                Math.max(
                        inProgress.size(),
                        done.size()
                )
        );

        String border = "+"
                + "-".repeat(width + 2)
                + "+";

        StringBuilder board = new StringBuilder();

        board.append(border)
                .append("  ")
                .append(border)
                .append("  ")
                .append(border)
                .append(newline);

        board.append(
                        String.format(
                                "| %-" + width + "s |",
                                "TODO"
                        )
                )
                .append("  ")
                .append(
                        String.format(
                                "| %-" + width + "s |",
                                "IN_PROGRESS"
                        )
                )
                .append("  ")
                .append(
                        String.format(
                                "| %-" + width + "s |",
                                "DONE"
                        )
                )
                .append(newline);

        board.append(border)
                .append("  ")
                .append(border)
                .append("  ")
                .append(border)
                .append(newline);

        for (int i = 0; i < maxRows; i++) {

            String todoRow =
                    i < todo.size()
                            ? todo.get(i)
                            : "";

            String progressRow =
                    i < inProgress.size()
                            ? inProgress.get(i)
                            : "";

            String doneRow =
                    i < done.size()
                            ? done.get(i)
                            : "";

            board.append(
                            String.format(
                                    "| %-" + width + "s |",
                                    todoRow
                            )
                    )
                    .append("  ")
                    .append(
                            String.format(
                                    "| %-" + width + "s |",
                                    progressRow
                            )
                    )
                    .append("  ")
                    .append(
                            String.format(
                                    "| %-" + width + "s |",
                                    doneRow
                            )
                    )
                    .append(newline);
        }

        board.append(border)
                .append("  ")
                .append(border)
                .append("  ")
                .append(border)
                .append(newline);

        return board.toString();
    }
}
