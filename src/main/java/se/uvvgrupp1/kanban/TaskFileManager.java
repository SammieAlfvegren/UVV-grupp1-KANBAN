package se.uvvgrupp1.kanban;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TaskFileManager {

    private static final String DEFAULT_FILE = "tasks.txt";

    private TaskFileManager() {
    }

    /**
     * Loads tasks from the default file.
     *
     * @return list of tasks
     */
    public static List<Task> loadTasks() {
        return loadTasks(DEFAULT_FILE);
    }

    /**
     * Saves tasks to the default file.
     *
     * @param tasks list of tasks
     */
    public static void saveTasks(List<Task> tasks) {
        saveTasks(tasks, DEFAULT_FILE);
    }

    /**
     * Loads all tasks from the specified file.
     *
     * @param fileName file to load from
     * @return list of tasks
     */
    public static List<Task> loadTasks(String fileName) {

        List<Task> tasks = new ArrayList<>();

        Path path = Path.of(fileName);

        if (!Files.exists(path)) {
            return tasks;
        }

        try (BufferedReader reader = Files.newBufferedReader(path)) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.isBlank()) {
                    continue;
                }

                String[] parts = line.split(";");

                if (parts.length != 3) {
                    continue;
                }

                int id = Integer.parseInt(parts[0]);
                String title = parts[1];
                Status status = Status.valueOf(parts[2]);

                tasks.add(new Task(id, title, status));
            }

        } catch (IOException e) {
            throw new RuntimeException("Could not load tasks.", e);
        }

        return tasks;
    }

    /**
     * Saves all tasks to the specified file.
     *
     * @param tasks list of tasks
     * @param fileName file to save to
     */
    public static void saveTasks(
            List<Task> tasks,
            String fileName) {

        Path path = Path.of(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(path)) {

            for (Task task : tasks) {
                writer.write(task.toString());
                writer.newLine();
            }

        } catch (IOException e) {
            throw new RuntimeException("Could not save tasks.", e);
        }
    }
}