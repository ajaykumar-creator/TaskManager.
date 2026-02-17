package manage;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserManager userManager = new UserManager();
        TaskManager taskManager = new TaskManager();

        boolean runApplication = true;

        while (runApplication) {

            User currentUser = userManager.run();
            int isCurrentPosition = 0;

            boolean continueMenu = true;

            while (continueMenu) {

                System.out.println("Menu:");
                System.out.println("1.Add task");
                System.out.println("2.List the tasks");
                System.out.println("3.Update");
                System.out.println("4.Delete");
                System.out.println("5.Exit");
                System.out.println("Enter your choice:");

                String input = sc.nextLine();

                if (input.equals("1")) {
                    taskManager.addTitle(currentUser, isCurrentPosition, sc);
                }
                else if (input.equals("2")) {
                    taskManager.listTask(currentUser, sc);
                }
                else if (input.equals("3")) {
                    taskManager.update(currentUser, sc);
                }
                else if (input.equals("4")) {
                    taskManager.delete(currentUser, sc);
                }
                else if (input.equals("5")) {
                    System.out.println("Thank you for using!");
                    continueMenu = false;
                }
                else {
                    System.out.println("Invalid choice!");
                }
            }


        }
    }
}