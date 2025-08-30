
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TodoList todo = new TodoList();
        todo.loadFromFile();

        while (true) {
            System.out.println("\n===== TO-DO LIST =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task Done");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.println();
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task title: ");
                    String title = sc.nextLine();
                    todo.addTask(title);
                    break;
                case 2:
                    todo.viewTasks();
                    break;
                case 3:
                    System.out.print("Enter task ID to mark done: ");
                    int doneId = sc.nextInt();
                    todo.markTaskDone(doneId);
                    break;
                case 4:
                    System.out.print("Enter task ID to delete: ");
                    int deleteId = sc.nextInt();
                    todo.deleteTask(deleteId);
                    break;
                case 5:
                    todo.saveToFile();
                    System.out.print("Tasks saved. Exiting... ");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}