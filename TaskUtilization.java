package manage;

import java.util.Scanner;

public class TaskUtilization {
    public static boolean gettingTitle(User currentUser) {
        boolean istaskUpdated = false;

        for (int count = 0; count < currentUser.getTaskArray().length; count++) {
            if (currentUser.getTaskArray()[count] != null) {
                int numb = count + 1;
                System.out.println(
                        numb + ". " +
                                currentUser.getTaskArray()[count].getTitle()

                );
                istaskUpdated = true;
            }
        }
        return istaskUpdated;
    }
    public static boolean gettingContinue (){
        Scanner sc= new Scanner(System.in);
        boolean exitedUpdate = false;
        boolean askedContinue = false;
        while (!askedContinue && !exitedUpdate) {

            System.out.println("Do you want to continue? (yes/no/exit)");
            String answer = sc.nextLine();

            if (answer.equals("yes")) {
                askedContinue = true;
            } else if (answer.equals("no")) {
                exitedUpdate = true;
                askedContinue = true;

            } else if (answer.equals("exit")) {
//                System.out.println("Returning to menu!");
                exitedUpdate = true;
                askedContinue = true;

            } else {
                System.out.println("ohh! you're wrong . Enter a correct value!");
            }
        }
        return!exitedUpdate;
    }
    public static void checkTasks(boolean hasTask) {
        if (!hasTask) {
            System.out.println("No tasks available.");
            return;
        }
    }

    public static void displayTasks(User currentUser) {

        for (int count = 0; count < currentUser.getTaskArray().length; count++) {

            if (currentUser.getTaskArray()[count] != null) {

                int numb = count + 1;

                System.out.println(
                        numb + ". " +
                                currentUser.getTaskArray()[count].getTitle()
                );
            }
        }
    }
}
