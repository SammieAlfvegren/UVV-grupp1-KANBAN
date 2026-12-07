package se.uvvgrupp1.kanban;

import java.util.List;
import java.util.Set;
import java.util.random.RandomGenerator;
import java.util.stream.Collectors;

public class TaskManager {

    private TaskManager() {
    }

    /**
     * Adds a task to a list. Added task's status will be TODO.
     * @param taskList Lists that holds all current tasks.
     * @param text What the task entails.
     */
    public static void createTask(List<Task> taskList, String text) {
        taskList.add(new Task(generateId(taskList), text, Status.TODO));
    }

    /**
     * Changes status of task in argument
     * @param taskList Lists that holds all current tasks.
     * @param id An int that works as a unique id of a specific task.
     * @param newStatus The status to assign to the task.
     * @return returns true if a task with the given id was found and updated, otherwise false.
     */
    public static boolean moveTask(List<Task> taskList, int id, Status newStatus) {
        for (Task task : taskList) {
            if (task.getId() == id) {
                task.setStatus(newStatus);
                return true;
            }
        }
        return false;
    }

    /**
     * Removes the task with specified id.
     * @param taskList Lists that holds all current tasks.
     * @param id Unique id represented by an int.
     * @return returns true if a task with the given id was found and removed, otherwise false.
     */
    public static boolean removeTask(List<Task> taskList, int id) {
        int counter = 0;
        for (Task task : taskList) {
            if (task.getId() == id) {
                taskList.remove(counter);
                return true;
            }
            counter++;
        }
        return false;
    }

    /**
     * Generates an int which has no duplicates in a specific list.
     * @param taskList Lists that holds all current tasks.
     * @return Unique id represented by an int.
     */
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