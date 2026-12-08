package se.uvvgrupp1.kanban;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class TaskManagerTest {

    private List<Task> tasks;

    @BeforeEach
    void setUp() {
        tasks = new ArrayList<>();
    }

    @Test
    void createTaskTest_addsTaskWithTodoStatus() {
        TaskManager.createTask(tasks, "Do something");

        assertEquals(1, tasks.size());
        assertEquals("Do something", tasks.get(0).getTitle());
        assertEquals(Status.TODO, tasks.get(0).getStatus());
    }

    @Test
    void createTaskTest_generatesUniqueIdsBetween1And1000() {
        for (int i = 0; i < 1000; i++) {
            TaskManager.createTask(tasks, "Task " + i);
        }

        Set<Integer> ids = new HashSet<>();
        for (Task task : tasks) {
            int id = task.getId();
            assertTrue(id >= 1 && id <= 1000, "ID out of range: " + id);
            assertTrue(ids.add(id), "Duplicate ID generated: " + id);
        }

        assertEquals(1000, ids.size());
    }

    @Test
    void createTaskTest_throws_whenNoFreeIdsLeft() {
        for (int i = 1; i <= 1000; i++) {
            tasks.add(new Task(i, "Task " + i, Status.TODO));
        }

        assertThrows(IllegalStateException.class,
                () -> TaskManager.createTask(tasks, "One too many"));
        assertEquals(1000, tasks.size());
    }

    @Test
    void createTaskTest_canUseLastFreeId() {
        for (int i = 1; i <= 999; i++) {
            tasks.add(new Task(i, "Task " + i, Status.TODO));
        }

        TaskManager.createTask(tasks, "Last one");

        assertEquals(1000, tasks.size());
        assertEquals(1000, tasks.get(999).getId());
    }

    @Test
    void moveTaskTest_changesStatusAndReturnsTrue() {
        tasks.add(new Task(5, "Task", Status.TODO));

        boolean result = TaskManager.moveTask(tasks, 5, Status.DONE);

        assertTrue(result);
        assertEquals(Status.DONE, tasks.get(0).getStatus());
    }

    @Test
    void moveTaskTest_returnsFalseWhenIdNotFound() {
        tasks.add(new Task(5, "Task", Status.TODO));

        assertFalse(TaskManager.moveTask(tasks, 99, Status.DONE));
        assertEquals(Status.TODO, tasks.get(0).getStatus());
    }

    @Test
    void removeTaskTest_removesTaskAndReturnsTrue() {
        tasks.add(new Task(1, "Task", Status.TODO));
        tasks.add(new Task(2, "Task", Status.TODO));

        boolean result = TaskManager.removeTask(tasks, 1);

        assertTrue(result);
        assertEquals(1, tasks.size());
        assertEquals(2, tasks.get(0).getId());
    }

    @Test
    void removeTaskTest_returnsFalse_whenIdNotFound() {
        tasks.add(new Task(1, "Task", Status.TODO));

        assertFalse(TaskManager.removeTask(tasks, 99));
        assertEquals(1, tasks.size());
    }

    @Test
    void removeTaskTest_returnsFalse_onEmptyList() {
        assertFalse(TaskManager.removeTask(tasks, 1));
    }
}