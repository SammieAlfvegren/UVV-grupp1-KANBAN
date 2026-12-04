package se.uvvgrupp1.kanban;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TaskFileManagerTest {

    private static final String TEST_FILE = "test-tasks.txt";

    @Test
    void saveTasks() {

        List<Task> tasks = new ArrayList<>();

        tasks.add(new Task(
                1,
                "README",
                Status.TODO
        ));

        assertDoesNotThrow(() ->
                TaskFileManager.saveTasks(
                        tasks,
                        TEST_FILE
                )
        );
    }

    @Test
    void loadTasks() {

        List<Task> tasks = new ArrayList<>();

        tasks.add(new Task(
                1,
                "README",
                Status.TODO
        ));

        tasks.add(new Task(
                2,
                "Tester",
                Status.DONE
        ));

        TaskFileManager.saveTasks(
                tasks,
                TEST_FILE
        );

        List<Task> loaded =
                TaskFileManager.loadTasks(
                        TEST_FILE
                );

        assertEquals(2, loaded.size());

        assertEquals(
                "README",
                loaded.get(0).getTitle()
        );

        assertEquals(
                Status.TODO,
                loaded.get(0).getStatus()
        );

        assertEquals(
                "Tester",
                loaded.get(1).getTitle()
        );

        assertEquals(
                Status.DONE,
                loaded.get(1).getStatus()
        );
    }

    @Test
    void loadEmptyFile() {

        TaskFileManager.saveTasks(
                new ArrayList<>(),
                TEST_FILE
        );

        List<Task> loaded =
                TaskFileManager.loadTasks(
                        TEST_FILE
                );

        assertTrue(loaded.isEmpty());
    }
}