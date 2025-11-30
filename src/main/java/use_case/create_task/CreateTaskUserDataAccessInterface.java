package use_case.create_task;

import entities.Task;

public interface CreateTaskUserDataAccessInterface {
    /**
     * Adds a new task for the specified user.
     * @param userId the ID of the user
     * @param task the task to add
     * @return success or error message
     */
    String addTask(String userId, Task task);
}
