package use_case.create_task;

import entities.Task;
import entities.TaskBuilder;

import java.time.LocalDateTime;

public class CreateTaskInteractor implements CreateTaskInputBoundary {
    private CreateTaskUserDataAccessInterface userDataAccess;
    private CreateTaskOutputBoundary presenter;

    public CreateTaskInteractor(CreateTaskUserDataAccessInterface userDataAccess, CreateTaskOutputBoundary presenter){
        this.presenter = presenter;
        this.userDataAccess = userDataAccess;
    }


    @Override
    public void execute(CreateTaskInputData InputData) {
        try {
            String userId = InputData.getUserId();
            String taskName = InputData.getTaskName();
            LocalDateTime startTime = InputData.getStartTime();
            LocalDateTime deadline = InputData.getDeadline();
            String taskGroup = InputData.getTaskGroup();
            boolean status = InputData.getstatus();
            int priority = InputData.getPriority();
            String description = InputData.getDescription();

            Task newTask = new TaskBuilder()
                    .setTaskName(taskName)
                    .setStartTime(startTime)
                    .setDeadline(deadline)
                    .setTaskGroup(taskGroup)
                    .setStatus(status)
                    .setPriority(priority)
                    .setDescription(description)
                    .build();

            String result = userDataAccess.addTask(userId, newTask);

            if (result.contains("Successfully")) {
                CreateTaskOutputData outputData = new CreateTaskOutputData(taskName, result);
                presenter.prepareSuccessView(outputData);
            } else {
                presenter.prepareFailView(result);
            }
        } catch (Exception e) {
            presenter.prepareFailView("Failed to create task: " + e.getMessage());
        }
    }
}
