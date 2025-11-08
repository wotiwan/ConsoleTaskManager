package Service;

import java.util.Scanner;

public class UserInputHandler extends TaskManager {
    // TODO: Можно создать только один Scanner
    public void userCreateNewTask() {
        System.out.println("Enter new task description: ");
        Scanner scanner = new Scanner(System.in);
        createNewTask(scanner.nextLine());
    }

    public void userMakeCompleted() {
        System.out.println("Enter task id");
        Scanner scanner1 = new Scanner(System.in);
        makeCompleted(Integer.parseInt(scanner1.nextLine()), true);
    }

    public void userDeleteTask() {
        System.out.println("Enter task id");
        Scanner scanner1 = new Scanner(System.in);
        deleteTask(Integer.parseInt(scanner1.nextLine()));
    }

}
