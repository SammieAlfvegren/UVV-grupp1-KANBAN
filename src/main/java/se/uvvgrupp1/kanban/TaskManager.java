// TaskManager
// Ansvarar för programmets logik.

// TaskManager används när användaren vill:

// Skapa uppgifter
// Flytta uppgifter
// Ta bort uppgifter
// TaskManager fungerar som länken mellan användaren och tavlan.

package se.uvvgrupp1.kanban;

import java.util.List;
import java.util.Set;
import java.util.random.RandomGenerator;
import java.util.stream.Collectors;

public class TaskManager {

    private TaskManager() {
    }

    public static void createTask(List<Task> taskList, String text) {
        taskList.add(new Task(generateId(taskList), text, Status.TODO));
        TaskFileManager.saveTasks(taskList);
    }

    public static boolean moveTask(List<Task> taskList, int id, Status newStatus) {
        for (Task task : taskList) {
            if (task.getId() == id) {
                task.setStatus(newStatus);
                TaskFileManager.saveTasks(taskList);
                return true;
            }
        }
        return false;
    }

    public static boolean removeTask(List<Task> taskList, int id) {
        int counter = 0;
        for (Task task : taskList) {
            if (task.getId() == id) {
                taskList.remove(counter);
                TaskFileManager.saveTasks(taskList);
                return true;
            }
            counter++;
        }
        return false;
    }

    private static int generateId(List<Task> taskList) {
        if (taskList.size() >= 1000) {
            throw new IllegalStateException("No free IDs left.");
        }

        Set<Integer> usedIds = taskList.stream()
                .map(Task::getId)
                .collect(Collectors.toSet());

        RandomGenerator random = RandomGenerator.getDefault();
        int randomID;
        do {
            randomID = random.nextInt(1, 1001);
        } while (usedIds.contains(randomID));

        return randomID;
    }

}