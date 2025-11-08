package Service;

import java.util.*;

public class TaskManager {

    private List<Task> tasks = new ArrayList<>();

    protected List<Task> getTasksObject() {
        return tasks;
    }

    public void printAllTasks() {
        System.out.println("----- Список всех задач -----");
        int tasksCounter = 1;
        for (Task task: tasks) {
            String completed = task.getCompleted() ? "Выполнено" : "В работе";
            System.out.println(
                    String.format("%d. %s. Cтатус: %s", tasksCounter++, task.getDescription(), completed));
        }
    }

    public void createNewTask(String description) {
        Task new_task = new Task(description);
        tasks.add(new_task);
    }

    protected void createNewTask(String description, boolean isCompleted) {
        Task new_task = new Task(description, isCompleted);
        tasks.add(new_task);
    }

    // TODO: Добавить проверку индексов
    public void makeCompleted(int id, boolean completed) {
        tasks.get(id-1).setCompleted(completed);
    }

    public void deleteTask(int id) {
        tasks.remove(id-1);
    }

}
