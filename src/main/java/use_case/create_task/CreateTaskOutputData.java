package use_case.create_task;

public class CreateTaskOutputData {
    private final String taskName;
    private final String message;

    public CreateTaskOutputData(String taskName, String message) {
        this.taskName = taskName;
        this.message = message;
    }

    public String getTaskName() {
        return taskName;
    }

    public String getMessage() {
        return message;
    }
}
