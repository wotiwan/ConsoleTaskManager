import Service.TasksLoader;
import Service.UserInputHandler;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UserInputHandler tm = new UserInputHandler();

        TasksLoader.load(tm);

        while (true) {
            System.out.println(
                    "==== Менеджер задач ==== \n" +
                            "1. Показать задачи \n" +
                            "2. Добавить задачу \n" +
                            "3. Отметить выполненной \n" +
                            "4. Удалить задачу \n" +
                            "5. Сохранить и выйти \n"
            );

            Scanner scanner = new Scanner(System.in);
            int userInput = Integer.parseInt(scanner.nextLine());

            switch (userInput) {
                case 1 -> tm.printAllTasks();
                case 2 -> tm.userCreateNewTask();
                case 3 -> tm.userMakeCompleted();
                case 4 -> tm.userDeleteTask();
                case 5 -> {
                    TasksLoader.save(tm);
                    return;
                }
                default -> System.out.println("not Supported!");
            }


            System.out.println();
        }

    }
}