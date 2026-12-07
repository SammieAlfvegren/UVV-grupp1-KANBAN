package se.uvvgrupp1.kanban;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KanbanBoardTest {

    @Test
    void shouldAddTaskToBoard() {
        KanbanBoard board = new KanbanBoard();
        Task task = new Task(1, "Write tests", Status.TODO);

        board.addTask(task);

        assertEquals(List.of(task), board.getTaskByStatus(Status.TODO));
    }

    @Test
    void shouldReturnOnlyTasksWithRequestedStatus() {
        KanbanBoard board = new KanbanBoard();
        Task todoTask = new Task(1, "Update README", Status.TODO);
        Task doneTask = new Task(2, "Write tests", Status.DONE);
        board.addTask(todoTask);
        board.addTask(doneTask);

        assertEquals(List.of(todoTask), board.getTaskByStatus(Status.TODO));
        assertEquals(List.of(doneTask), board.getTaskByStatus(Status.DONE));
        assertTrue(board.getTaskByStatus(Status.IN_PROGRESS).isEmpty());
    }

    @Test
    void shouldClearTasksFromBoard() {
        KanbanBoard board = new KanbanBoard();
        board.addTask(new Task(1, "Write tests", Status.TODO));
        board.addTask(new Task(2, "Update README", Status.DONE));

        board.clear();

        assertTrue(board.getTaskByStatus(Status.TODO).isEmpty());
        assertTrue(board.getTaskByStatus(Status.DONE).isEmpty());
    }

    @Test
    void shouldFormatStatusBoxesVertically() {
        KanbanBoard board = new KanbanBoard();
        board.addTask(new Task(1, "Write tests", Status.TODO));

        String formattedBoard = board.formatBoard();
        String newline = System.lineSeparator();

        assertTrue(formattedBoard.contains(newline + "| TODO "));
        assertTrue(formattedBoard.contains(newline + "| IN_PROGRESS "));
        assertTrue(formattedBoard.contains(newline + "| DONE "));
        assertTrue(formattedBoard.contains("| [1] Write tests"));
        assertTrue(formattedBoard.contains("| (No assignments)"));
    }
}