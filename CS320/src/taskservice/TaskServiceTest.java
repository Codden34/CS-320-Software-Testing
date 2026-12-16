package taskservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TaskServiceTest {

    private TaskService taskService;
    private Task task;

    // What we are doing here is establishing a new task service
    // and task object before each test. This allows us to run
    // each test independently without affecting the other tests.
    @BeforeEach
    void setUp() {

        taskService = new TaskService();

        task = new Task(
                "T001",
                "Software Testing",
                "Create and execute unit tests."
        );
    }

    // Here we are verifying that a task can be added to our
    // service and that its information is stored correctly.
    @Test
    void testAddTask() {

        taskService.addTask(task);

        assertNotNull(taskService.getTask("T001"));
        assertEquals("T001",
                taskService.getTask("T001").getTaskId());
        assertEquals("Software Testing",
                taskService.getTask("T001").getName());
        assertEquals("Create and execute unit tests.",
                taskService.getTask("T001").getDescription());
    }

    // We need to make sure our service can store multiple
    // tasks as long as each task has a unique ID.
    @Test
    void testAddMultipleTasks() {

        Task secondTask = new Task(
                "T002",
                "Code Review",
                "Review the application source code."
        );

        taskService.addTask(task);
        taskService.addTask(secondTask);

        assertEquals(task, taskService.getTask("T001"));
        assertEquals(secondTask, taskService.getTask("T002"));
    }

    // What we are doing here is attempting to add two tasks
    // with the same ID to verify that duplicates are rejected.
    @Test
    void testAddDuplicateTask() {

        taskService.addTask(task);

        Task duplicateTask = new Task(
                "T001",
                "Duplicate Task",
                "This task should not be added."
        );

        assertThrows(IllegalArgumentException.class, () -> {
            taskService.addTask(duplicateTask);
        });
    }

    // We also need to verify that a null task cannot
    // be added to our collection.
    @Test
    void testAddNullTask() {

        assertThrows(IllegalArgumentException.class, () -> {
            taskService.addTask(null);
        });
    }

    // Here we are adding a task and then removing it using
    // its unique ID to verify that the deletion was successful.
    @Test
    void testDeleteTask() {

        taskService.addTask(task);
        taskService.deleteTask("T001");

        assertNull(taskService.getTask("T001"));
    }

    // We need to make sure our service handles an attempt
    // to delete a task that does not exist.
    @Test
    void testDeleteNonexistentTask() {

        assertThrows(IllegalArgumentException.class, () -> {
            taskService.deleteTask("T999");
        });
    }

    // What we are doing here is updating the name of an
    // existing task and verifying that the change was made.
    @Test
    void testUpdateTaskName() {

        taskService.addTask(task);
        taskService.updateTaskName("T001", "Regression Testing");

        assertEquals("Regression Testing",
                taskService.getTask("T001").getName());
    }

    // We are checking what happens when we attempt to update
    // the name of a task that does not exist in our service.
    @Test
    void testUpdateNonexistentTaskName() {

        assertThrows(IllegalArgumentException.class, () -> {
            taskService.updateTaskName("T999", "Updated Name");
        });
    }

    // We need to make sure the original character limit
    // still applies when updating a task through our service.
    @Test
    void testUpdateTaskNameTooLong() {

        taskService.addTask(task);

        assertThrows(IllegalArgumentException.class, () -> {
            taskService.updateTaskName("T001", "A".repeat(21));
        });

        assertEquals("Software Testing",
                taskService.getTask("T001").getName());
    }

    // Here we verify that a null name is rejected and
    // that the original task name remains unchanged.
    @Test
    void testUpdateTaskNameNull() {

        taskService.addTask(task);

        assertThrows(IllegalArgumentException.class, () -> {
            taskService.updateTaskName("T001", null);
        });

        assertEquals("Software Testing",
                taskService.getTask("T001").getName());
    }

    // What we are doing here is updating the description
    // of an existing task and verifying the new information.
    @Test
    void testUpdateTaskDescription() {

        taskService.addTask(task);

        taskService.updateTaskDescription(
                "T001",
                "Execute regression tests."
        );

        assertEquals("Execute regression tests.",
                taskService.getTask("T001").getDescription());
    }

    // We follow the same process to make sure the service
    // rejects updates to tasks that do not exist.
    @Test
    void testUpdateNonexistentTaskDescription() {

        assertThrows(IllegalArgumentException.class, () -> {
            taskService.updateTaskDescription(
                    "T999", "Updated description");
        });
    }

    // Here we are verifying that an updated description
    // cannot exceed the customer's 50-character limit.
    @Test
    void testUpdateTaskDescriptionTooLong() {

        taskService.addTask(task);

        assertThrows(IllegalArgumentException.class, () -> {
            taskService.updateTaskDescription(
                    "T001", "A".repeat(51));
        });

        assertEquals("Create and execute unit tests.",
                taskService.getTask("T001").getDescription());
    }

    // We need to make sure a null description is rejected
    // without removing or changing the original description.
    @Test
    void testUpdateTaskDescriptionNull() {

        taskService.addTask(task);

        assertThrows(IllegalArgumentException.class, () -> {
            taskService.updateTaskDescription("T001", null);
        });

        assertEquals("Create and execute unit tests.",
                taskService.getTask("T001").getDescription());
    }

    // What we are doing here is verifying that attempting
    // to add a duplicate ID does not overwrite the original task.
    @Test
    void testDuplicateTaskPreservesOriginal() {

        taskService.addTask(task);

        Task duplicateTask = new Task(
                "T001",
                "Duplicate Task",
                "This should not overwrite the original task."
        );

        assertThrows(IllegalArgumentException.class, () -> {
            taskService.addTask(duplicateTask);
        });

        assertSame(task, taskService.getTask("T001"));

        assertEquals("Software Testing",
                taskService.getTask("T001").getName());
    }

    // Finally, we need to make sure updating the name and
    // description does not change the original task ID.
    @Test
    void testUpdatePreservesTaskId() {

        taskService.addTask(task);

        taskService.updateTaskName(
                "T001", "Regression Testing");

        taskService.updateTaskDescription(
                "T001", "Execute regression tests.");

        assertEquals("T001",
                taskService.getTask("T001").getTaskId());
    }
}
