package se.uvvgrupp1.kanban;

import java.util.List;
import java.util.Scanner;

public class KanbanCLI {
    private final Scanner scanner = new Scanner(System.in);

    private int readMenuChoice() {
        if (validInt()) {
            return scanner.nextInt();
        } else {
            return -1;
        }
    }

    private void createTask(List<Task> taskList) {
        String taskMessage = scanner.nextLine();

        if (taskMessage.length() > 100) {

            //Kalla på metod eller skriva ut felmeddelande lokalt

        } else {
            TaskManager.createTask(taskList, taskMessage);
        }
    }

    // Read an ID/status, call TaskManager.moveTask(...)
    private void moveTask() {
        //Oklart hur det ska samspela med printouts
        if (validInt()) {
            TaskManager.moveTask(null, scanner.nextInt())
        }
    } 

    // Read an ID, call TaskManager.removeTask(...)
    private void removeTask() {

    } 


    private boolean validInt() {
        if (scanner.hasNext()) {
            return scanner.hasNextInt();
        }
        return false;
    }
}
