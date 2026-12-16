package taskservice;

public class Task {

    // Here we establish the variables that will make up each task.
    // We use final for the task ID because it cannot be changed
    // once the task has been created.
    private final String taskId;
    private String name;
    private String description;

    // What we are doing here is creating the constructor that
    // initializes each task and validates the information being passed in.
    public Task(String taskId, String name, String description) {

        // We need to make sure the task ID is not null
        // and does not exceed 10 characters.
        if (taskId == null || taskId.length() > 10) {
            throw new IllegalArgumentException("Invalid task ID");
        }

        this.taskId = taskId;

        // We use our setter methods to validate the name and
        // description instead of repeating the same validation code.
        setName(name);
        setDescription(description);
    }

    // Here we establish our getter methods so we can retrieve
    // the information associated with each task.
    public String getTaskId() {
        return taskId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    // What we are doing here is allowing the task name to be
    // updated while maintaining the customer's requirements.
    public void setName(String name) {

        if (name == null || name.length() > 20) {
            throw new IllegalArgumentException("Invalid task name");
        }

        this.name = name;
    }

    // We follow the same validation process for the description,
    // but this time we allow a maximum of 50 characters.
    public void setDescription(String description) {

        if (description == null || description.length() > 50) {
            throw new IllegalArgumentException("Invalid task description");
        }

        this.description = description;
    }
}

