package Service;

public class Task {

    // Увеличивается при каждом создании нового объекта Task. Гарантирует уникальный id
    // Не используется пока
    private static int tasksCount = 0;
    private final  int ID;
    private String description; // Описание задачи
    private boolean completed = false; // Статус выполнения


    // Создание таски всегда с описанием
    protected Task(String description) {
        this.ID = ++tasksCount;
        this.description = description;
    }

    protected Task(String description, boolean isCompleted) {
        this.ID = ++tasksCount;
        this.description = description;
        this.completed = isCompleted;
    }

    protected int getId() {
        return ID;
    }

    protected void setDescription(String description) {
        this.description = description;
    }
    protected String getDescription() {
        return description;
    }

    protected boolean getCompleted() {
        return completed;
    }
    protected void setCompleted(boolean completed) {
        this.completed = completed;
    }




}
