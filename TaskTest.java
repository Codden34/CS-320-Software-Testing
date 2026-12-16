package taskservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TaskTest {

    // What we are doing here is verifying that a task can be
    // created and that each field stores the correct information.
    @Test
    void testTaskCreation() {
        Task task = new Task("T001", "Software Testing",
                "Create and execute unit tests.");

        assertEquals("T001", task.getTaskId());
        assertEquals("Software Testing", task.getName());
        assertEquals("Create and execute unit tests.",
                task.getDescription());
    }

    // We are checking the maximum character limit to make sure
    // a task ID containing exactly 10 characters is accepted.
    @Test
    void testTaskIdMaximumLength() {
        Task task = new Task("1234567890", "Testing", "Test task");

        assertEquals("1234567890", task.getTaskId());
    }

    // We need to make sure an ID exceeding the customer's
    // character limit is rejected.
    @Test
    void testTaskIdTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("12345678901", "Testing", "Test task");
        });
    }

    // Here we verify that a task cannot be created without
    // a valid task ID.
    @Test
    void testTaskIdNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task(null, "Testing", "Test task");
        });
    }

    // What we are doing here is testing the upper boundary
    // of 20 characters for the task name.
    @Test
    void testNameMaximumLength() {
        String name = "A".repeat(20);
        Task task = new Task("T001", name, "Test task");

        assertEquals(name, task.getName());
    }

    // We exceed the character limit by one to verify that
    // the validation process rejects an invalid name.
    @Test
    void testNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("T001", "A".repeat(21), "Test task");
        });
    }

    // We also need to verify that a null name is rejected.
    @Test
    void testNameNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("T001", null, "Test task");
        });
    }

    // Here we establish the maximum valid description length
    // and verify that all 50 characters are accepted.
    @Test
    void testDescriptionMaximumLength() {
        String description = "A".repeat(50);
        Task task = new Task("T001", "Testing", description);

        assertEquals(description, task.getDescription());
    }

    // We are testing what happens when the description
    // exceeds the customer's specified character limit.
    @Test
    void testDescriptionTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("T001", "Testing", "A".repeat(51));
        });
    }

    // We need to make sure a task cannot be created
    // with a null description.
    @Test
    void testDescriptionNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("T001", "Testing", null);
        });
    }

    // What we are doing here is verifying that an existing
    // task name can be updated with valid information.
    @Test
    void testUpdateName() {
        Task task = new Task("T001", "Testing", "Test task");

        task.setName("Updated Testing");

        assertEquals("Updated Testing", task.getName());
    }

    // We need to make sure the character limit still applies
    // when updating an existing task.
    @Test
    void testUpdateNameTooLong() {
        Task task = new Task("T001", "Testing", "Test task");

        assertThrows(IllegalArgumentException.class, () -> {
            task.setName("A".repeat(21));
        });

        assertEquals("Testing", task.getName());
    }

    // Here we verify that an invalid update does not
    // remove or overwrite the original task name.
    @Test
    void testUpdateNameNull() {
        Task task = new Task("T001", "Testing", "Test task");

        assertThrows(IllegalArgumentException.class, () -> {
            task.setName(null);
        });

        assertEquals("Testing", task.getName());
    }

    // We are verifying that the description can be updated
    // without having to create an entirely new task.
    @Test
    void testUpdateDescription() {
        Task task = new Task("T001", "Testing", "Test task");

        task.setDescription("Updated task description");

        assertEquals("Updated task description",
                task.getDescription());
    }

    // We follow the same validation process to make sure
    // an updated description cannot exceed 50 characters.
    @Test
    void testUpdateDescriptionTooLong() {
        Task task = new Task("T001", "Testing", "Test task");

        assertThrows(IllegalArgumentException.class, () -> {
            task.setDescription("A".repeat(51));
        });

        assertEquals("Test task", task.getDescription());
    }

    // What we are doing here is verifying that a null
    // description is rejected and the original value remains.
    @Test
    void testUpdateDescriptionNull() {
        Task task = new Task("T001", "Testing", "Test task");

        assertThrows(IllegalArgumentException.class, () -> {
            task.setDescription(null);
        });

        assertEquals("Test task", task.getDescription());
    }

    // Finally, we verify that updating the name and description
    // does not interfere with the original task ID.
    @Test
    void testTaskIdRemainsUnchanged() {
        Task task = new Task("T001", "Testing", "Test task");

        task.setName("Updated Testing");
        task.setDescription("Updated description");

        assertEquals("T001", task.getTaskId());
    }
}
