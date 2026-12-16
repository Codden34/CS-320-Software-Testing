package taskservice;

import java.util.HashMap;
import java.util.Map;

public class TaskService {

    // What we are doing here is establishing a HashMap to store
    // our tasks in memory using the task ID as the unique key.
    private final Map<String, Task> tasks = new HashMap<>();

    // Here we are creating a method that allows us to add
    // new tasks while preventing null tasks and duplicate IDs.
    public void addTask(Task task) {

        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }

        // We need to check whether the ID already exists
        // so we do not overwrite an existing task.
        if (tasks.containsKey(task.getTaskId())) {
            throw new IllegalArgumentException("Task ID already exists");
        }

        tasks.put(task.getTaskId(), task);
    }

    // What we are doing here is locating a task by its ID
    // and removing it from our collection.
    public void deleteTask(String taskId) {

        if (!tasks.containsKey(taskId)) {
            throw new IllegalArgumentException("Task ID not found");
        }

        tasks.remove(taskId);
    }

    // We establish this method so we can retrieve an existing
    // task and verify its information during our unit tests.
    public Task getTask(String taskId) {
        return tasks.get(taskId);
    }
  
    // Here we locate the task using its unique ID and update
    // the name without interfering with its other information.
    public void updateTaskName(String taskId, String name) {

        Task task = tasks.get(taskId);

        if (task == null) {
            throw new IllegalArgumentException("Task ID not found");
        }

        // We use the setter from our Task class so the same
        // validation requirements apply when updating a task.
        task.setName(name);
    }

    // What we are doing here is following the same process
    // for updating the description of an existing task.
    public void updateTaskDescription(String taskId, String description) {

        Task task = tasks.get(taskId);

        if (task == null) {
            throw new IllegalArgumentException("Task ID not found");
        }

        // We rely on our existing validation to prevent null
        // descriptions or descriptions exceeding 50 characters.
        task.setDescription(description);
    }
}
