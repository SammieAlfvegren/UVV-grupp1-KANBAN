package se.uvvgrupp1.kanban;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskTest {

    @Test
    void createTask() {

        Task task = new Task(
                1,
                "Skriva README",
                Status.TODO
        );

        assertEquals(1, task.getId());
        assertEquals("Skriva README", task.getTitle());
        assertEquals(Status.TODO, task.getStatus());
    }

    @Test
    void setTitle() {

        Task task = new Task(
                1,
                "Gammal titel",
                Status.TODO
        );

        task.setTitle("Ny titel");

        assertEquals("Ny titel", task.getTitle());
    }

    @Test
    void setStatus() {

        Task task = new Task(
                1,
                "Skriva README",
                Status.TODO
        );

        task.setStatus(Status.DONE);

        assertEquals(Status.DONE, task.getStatus());
    }

    @Test
    void toStringTest() {

        Task task = new Task(
                1,
                "README",
                Status.TODO
        );

        assertEquals(
                "1;README;TODO",
                task.toString()
        );
    }

    @Test
    void invalidId() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Task(
                        0,
                        "README",
                        Status.TODO
                )
        );
    }

    @Test
    void emptyTitle() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Task(
                        1,
                        "",
                        Status.TODO
                )
        );
    }

    @Test
    void nullTitle() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Task(
                        1,
                        null,
                        Status.TODO
                )
        );
    }

    @Test
    void nullStatus() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Task(
                        1,
                        "README",
                        null
                )
        );
    }

    @Test
    void emptySetTitle() {

        Task task = new Task(
                1,
                "README",
                Status.TODO
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> task.setTitle("")
        );
    }

    @Test
    void nullSetStatus() {

        Task task = new Task(
                1,
                "README",
                Status.TODO
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> task.setStatus(null)
        );
    }
}