package se.uvvgrupp1.kanban;

import java.util.List;
import java.util.Scanner;

public class KanbanCLI {

    private final Scanner scanner = new Scanner(System.in);

    private final KanbanBoard board = new KanbanBoard();

    private List<Task> taskList;

    /**
     * Clears the terminal window.
     */
    private void clearScreen() {

        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private void pause() {

        System.out.println();
        System.out.print("Tryck Enter för att fortsätta...");
        scanner.nextLine();
        scanner.nextLine();
    }

    /**
     * Starts the application.
     */
    public void start() {

        taskList = TaskFileManager.loadTasks();

        reloadBoard();

        boolean running = true;

        while (running) {

            clearScreen();

            System.out.println(board.formatBoard());

            System.out.println("""
                    
                    1. Skapa uppgift
                    2. Flytta uppgift
                    3. Ta bort uppgift
                    4. Avsluta
                    """);

            System.out.print("Val: ");

            int choice = readMenuChoice();

            switch (choice) {

                case 1 -> createTask();

                case 2 -> moveTask();

                case 3 -> removeTask();

                case 4 -> running = false;

                default -> {
                    System.out.println("Ogiltigt val.");
                pause();
                }
            }
        }
    }

    /**
     * Reads the selected menu option.
     *
     * @return selected menu option or -1
     */
    private int readMenuChoice() {

        if (validInt()) {
            return scanner.nextInt();
        }

        scanner.nextLine();

        return -1;
    }

    /**
     * Creates a new task.
     */
    private void createTask() {

        scanner.nextLine();

        String taskMessage;

        while (true) {

            System.out.print("Titel: ");

            taskMessage = scanner.nextLine();

            if (taskMessage.contains(";")) {

                System.out.println(
                        "Semikolon ';' är inte tillåtet i titlar. Försök igen."
                );

                continue;
            }

            break;
        }

        try {

            TaskManager.createTask(
                    taskList,
                    taskMessage
            );

            reloadBoard();

            TaskFileManager.saveTasks(taskList);

            System.out.println("Uppgiften skapades.");
            pause();

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }

    /**
     * Moves a task to a new status.
     */
    private void moveTask() {

        System.out.print("Task ID: ");

        if (!validInt()) {

            System.out.println("Ogiltigt ID.");
            pause();

            scanner.nextLine();

            return;
        }

        int id = scanner.nextInt();

        System.out.println("""
                
                1. TODO
                2. IN_PROGRESS
                3. DONE
                """);

        System.out.print("Ny status: ");

        if (!validInt()) {

            System.out.println("Ogiltigt val.");

            scanner.nextLine();

            return;
        }

        int choice = scanner.nextInt();

        Status status = switch (choice) {

            case 1 -> Status.TODO;
            case 2 -> Status.IN_PROGRESS;
            case 3 -> Status.DONE;

            default -> null;
        };

        if (status == null) {

            System.out.println("Ogiltigt val.");
            pause();

            return;
        }

        boolean moved = TaskManager.moveTask(
                taskList,
                id,
                status
        );

        if (moved) {

            reloadBoard();

            TaskFileManager.saveTasks(taskList);

            System.out.println("Uppgiften flyttades.");
            pause();

        } else {

            System.out.println("Ingen uppgift hittades.");
            pause();
        }
    }

    /**
     * Removes a task by ID.
     */
    private void removeTask() {

        System.out.print("Task ID: ");

        if (!validInt()) {

            System.out.println("Ogiltigt ID.");
            pause();

            scanner.nextLine();

            return;
        }

        int id = scanner.nextInt();

        boolean removed = TaskManager.removeTask(
                taskList,
                id
        );

        if (removed) {

            reloadBoard();

            TaskFileManager.saveTasks(taskList);

            System.out.println("Uppgiften togs bort.");
            pause();

        } else {

            System.out.println("Ingen uppgift hittades.");
            pause();
        }
    }

    /**
     * Synchronizes the board with the current task list.
     */
    private void reloadBoard() {

        board.clear();

        // KanbanBoard använder en egen lista.
        // Därför måste tavlan uppdateras efter varje ändring.
        for (Task task : taskList) {

            board.addTask(task);
        }
    }

    private boolean validInt() {

        if (scanner.hasNext()) {
            return scanner.hasNextInt();
        }

        return false;
    }
}