package Service;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;

public class TasksLoader {

    private static String[] parseString(String str) {
        return str.split("/separator");
    }
    public static void load(TaskManager tm) {
        File tmFile = new File("src/Service/tasks.txt");

        try {
            Scanner scanner = new Scanner(tmFile);

            while (scanner.hasNext()) {

                String[] parsedString = parseString(scanner.nextLine());

                try {
                    boolean isCompleted = Objects.equals(parsedString[1], "1");
                    tm.createNewTask(parsedString[0], isCompleted);
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println(e.getMessage());
                }

            }
            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }

    }

    public static void save(TaskManager tm) {
        List<Task> tasks = tm.getTasksObject();

        File tmFile = new File("src/Service/tasks.txt");

        try {
            tmFile.createNewFile();
            PrintWriter pw = new PrintWriter(tmFile);

            for (Task task: tasks) {
                pw.print(task.getDescription());
                pw.print("/separator");
                int isCompleted = task.getCompleted() ? 1 : 0;
                pw.println(isCompleted);
            }
            pw.close();

            System.out.println("Успешно сохранено!");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }



    }

}
