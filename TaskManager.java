package manage;

import java.util.Scanner;

public class TaskManager implements TaskManagerInterface {
    public void addTitle(User currentUser, int isCurrentPosition, Scanner sc) {
        boolean hasTask = false;

        for (int i = isCurrentPosition; i < currentUser.getTaskArray().length; i++) {
            Task task = currentUser.getTaskArray()[i];
            if (task != null) {
                if (!hasTask) {
                    System.out.println("these are your existing tasks");
                }
                hasTask = true;

                String status = task.getStatus();
                if (status == null) status = "to do";
                System.out.println((i + 1) + "." + task.getTitle());
                System.out.println("Status:" + status);
                if (task.getTitle() != null) {

                    System.out.println("description" + task.getDescription());
                }
            }
        }
        TaskUtilization.checkTasks(hasTask);
        boolean addLoop = true;

        while (addLoop) {
            System.out.println("Enter your Title or('exit' to exit):");
            String task = sc.nextLine();
            if (task.equals("exit")) {
                System.out.println("Returning to menu...");
                break;
            }

            String description;
            while (true) {
                System.out.println("Did you want to add description?(yes or no)");
                String descChoice = sc.nextLine();

                if (descChoice.equals("yes")) {
                    System.out.println("Enter a Task Description");
                    description = sc.nextLine();
                    break;
                } else if (descChoice.equals("no")) {
                    description = null;
                    break;
                } else {
                    System.out.println("you have entered a wrong value, please make sure a correct one");
                }
            }
            Task userTask = new Task(task, description);

            for (int count = 0; count < currentUser.getTaskArray().length; count++) {
                if (currentUser.getTaskArray()[count] == null) {
                    currentUser.getTaskArray()[count] = userTask;
                    System.out.println("Task Added successfully!");
                    break;
                }
            }

            boolean cont = TaskUtilization.gettingContinue();
            if (!cont) {
//                            System.out.println("Returning to menu...");
                addLoop = false;
            }
        }
    }

    public void listTask(User currentUser, Scanner sc) {
        boolean hasTask = false;
        for (int i = 0; i < currentUser.getTaskArray().length; i++) {
            if (currentUser.getTaskArray()[i] != null) {
                hasTask = true;
                break;
            }

        }

        TaskUtilization.checkTasks(hasTask);

        boolean continueListMenu = true;

        while (continueListMenu) {
            System.out.println("List Options:");
            System.out.println("1.To Do-tasks");
            System.out.println("2.On progress-tasks");
            System.out.println("3.Progress done-tasks");
            System.out.println("4.All Tasks");
            System.out.println("enter a list option or ('exit' to exit)");
            String option = sc.nextLine();
            boolean valid = false;
            if (option.equals("1")) {
                valid = true;

            }
            if (option.equals("2")) {
                valid = true;

            }
            if (option.equals("3")) {
                valid = true;

            }
            if (option.equals("4")) {
                valid = true;

            }
            if (option.equals("exit")) {
                valid = true;

            }
            if (!valid) {
                System.out.println("Invalid option! Please enter a correct value.");
                continue;
            }

            if (option.equals("exit")) {
                System.out.println("Returning to menu");
                break;
            }

            boolean isTaskAvailable = false;
            int displayNumber = 1;

            for (int count = 0; count < currentUser.getTaskArray().length; count++) {
                Task t = currentUser.getTaskArray()[count];
                if (t != null) {
                    String status = t.getStatus();
                    if (status == null) {
                        status = "To Do";
                    }
                    boolean showtask = false;
                    if ((option.equals("1") && status.equals("To Do"))) {
                        showtask = true;
                    }
                    if (option.equals("2") && status.equals("In Progress")) {
                        showtask = true;
                    }
                    if (option.equals("3") && status.equals("Progress Done")) {
                        showtask = true;
                    }
                    if (option.equals("4")) {
                        showtask = true;
                    }
                    if (showtask) {

                        System.out.println(displayNumber + ". " + t.getTitle());
                        System.out.println("   Status: " + status);
                        if (t.getDescription() != null) {
                            System.out.println("   Description: " + t.getDescription());
                        }
                        displayNumber++;
                        isTaskAvailable = true;
                    }
                }
            }

            if (isTaskAvailable) {
                System.out.println("These are your tasks");
            } else {
                System.out.println("No task Available here");
            }

            boolean askedContinue = false;
            boolean cont = TaskUtilization.gettingContinue();
            if (!cont) {
//                            System.out.println("Returning to menu...");
                continueListMenu = false;

            }
        }
    }

    public void update(User currentUser, Scanner sc) {
        boolean gettingTitle = TaskUtilization.gettingTitle(currentUser);

        if (!gettingTitle) {
            System.out.println("No task to update now");

            return;
        }

        boolean exitedUpdate = false;

        while (!exitedUpdate && gettingTitle) {


            System.out.println("Enter task number to update (or 'exit' to exit):");
            String input = sc.nextLine();

            if (input.equals("exit")) {
                System.out.println("Returning to menu...");
                exitedUpdate = true;
                break;
            }

            int replacement;

            try {
                int updatenumber = Integer.parseInt(input);
                replacement = updatenumber - 1;

                if (replacement < 0 ||
                        replacement >= currentUser.getTaskArray().length ||
                        currentUser.getTaskArray()[replacement] == null) {

                    throw new Exception("you are wrong! enter a valid one");
                }

            } catch (Exception e) {
                System.out.println("you are wrong! enter a valid one");


                TaskUtilization.displayTasks(currentUser);
                continue;
            }


            Task selectedTask = currentUser.getTaskArray()[replacement];
            System.out.println("Selected task details:");

            String status = selectedTask.getStatus();
            if (status == null) {
                status = "To Do";
            }

            System.out.println("Title: " + selectedTask.getTitle());

            System.out.println("Status: " + status);


            if (selectedTask.getDescription() != null) {
                System.out.println("Description: " + selectedTask.getDescription());
            } else {
                System.out.println("Description: -");
            }


            boolean updated = false;
            while (!updated && !exitedUpdate) {
                System.out.println("What do you want to update?");
                System.out.println("1. Title");
                System.out.println("2. Description");
                System.out.println("3. Status");

                System.out.println("Enter your choice: or ('exit'to exit)");

                String updateChoice = sc.nextLine();


                if (updateChoice.equals("1")) {

                    System.out.println("Enter new title:");
                    selectedTask.setTitle(sc.nextLine());
                    System.out.println("Title updated!");
                    updated = true;

                } else if (updateChoice.equals("2")) {

                    System.out.println("Enter new description:");
                    selectedTask.setDescription(sc.nextLine());
                    System.out.println("Description updated!");
                    updated = true;

                } else if (updateChoice.equals("3")) {

                    while (true) {


                        System.out.println("Choose status:");
                        System.out.println("1. To Do");
                        System.out.println("2. In Progress");
                        System.out.println("3. Progress Done");
                        System.out.println("choose an option ");

                        String statusChoice = sc.nextLine();

                        if (statusChoice.equals("1")) {
                            selectedTask.setStatus("To Do");
                            break;
                        } else if (statusChoice.equals("2")) {
                            selectedTask.setStatus("In Progress");
                            break;
                        } else if (statusChoice.equals("3")) {
                            selectedTask.setStatus("Progress Done");
                            break;
                        } else {
                            System.out.println("Enter valid status!");
                        }
                    }

                    System.out.println("Status updated!");
                    updated = true;
                } else if (updateChoice.equals("exit")) {
                    System.out.println("Returning to menu...");
                    exitedUpdate = true;
                    break;
                } else {
                    System.out.println("Invalid option! enter a correct one");

                }
            }

//                        System.out.println("Do you want to continue updating this task? (yes/no)");
//                        String cont = sc.nextLine();
//                        if (!cont.equalsIgnoreCase("yes")) {
//                            break;
//                        }


//                        System.out.println("Task updated!");
//                        break;


//                    if (!exitedUpdate) {
            boolean cont = TaskUtilization.gettingContinue();

            if (!cont) {
//                            System.out.println("Returning to menu...");
                exitedUpdate = true;
                break;
            }

        }
    }

    public void delete(User currentUser, Scanner sc) {
        boolean gettingTitle = TaskUtilization.gettingTitle(currentUser);

        if (!gettingTitle) {
            System.out.println("No task to delete");
            return;
        }


        boolean exitedDelete = false;

        while (true) {

            System.out.println("Enter task number to delete (or 'exit' to exit):");
            String input = sc.nextLine();

            if (input.equals("exit")) {
                System.out.println("Returning to menu...");
                exitedDelete = true;
                break;
            }

            int deleteIndex = 0;

            try {
                Integer deletenumber = Integer.valueOf(input);

                deleteIndex = deletenumber - 1;

                if (deleteIndex < 0 ||
                        deleteIndex >= currentUser.getTaskArray().length ||
                        currentUser.getTaskArray()[deleteIndex] == null) {

                    throw new Exception("you are wrong! enter a valid one");
                }

            } catch (Exception e) {
                System.out.println("you are wrong! enter a valid one");

                TaskUtilization.displayTasks(currentUser);
                continue;
            }

            currentUser.getTaskArray()[deleteIndex] = null;
            for (int i = 0; i < currentUser.getTaskArray().length - 1; i++) {
                if (currentUser.getTaskArray()[i] == null) {
                    for (int j = i + 1; j < currentUser.getTaskArray().length; j++) {
                        if (currentUser.getTaskArray()[j] != null) {
                            Task temp = currentUser.getTaskArray()[j];
                            currentUser.getTaskArray()[j] = currentUser.getTaskArray()[i];
                            currentUser.getTaskArray()[i] = temp;
                            break;
                        }
                    }
                }
            }

            System.out.println("Task Deleted!");

            boolean cont = TaskUtilization.gettingContinue();

            if (!cont) {
                break;
            }

            TaskUtilization.displayTasks(currentUser);

        }

    }
}

