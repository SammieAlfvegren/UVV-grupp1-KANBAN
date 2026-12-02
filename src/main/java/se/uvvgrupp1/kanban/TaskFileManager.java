package se.uvvgrupp1.kanban;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TaskFileManager {

    private static final String FILE_NAME = "tasks.txt";

    private TaskFileManager() {}

    /**
     * Loads all tasks from the file.
     *
     * @return list of tasks
     */
    public static List<Task> loadTasks() {

        List<Task> tasks = new ArrayList<>();

        Path path = Path.of(FILE_NAME);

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
     * Saves all tasks to the file.
     *
     * @param tasks list of tasks
     */
    public static void saveTasks(List<Task> tasks) {

        Path path = Path.of(FILE_NAME);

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
