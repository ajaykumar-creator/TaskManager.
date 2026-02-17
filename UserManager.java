package manage;

import java.util.Scanner;

public class UserManager implements UserManagerInterface {
    User[] User = new User[10];
    Scanner sc = new Scanner(System.in);

    public User run() {

        System.out.println("Welcome to Task Manager");
        System.out.println("Enter your username");
        String username = sc.nextLine();

        boolean isExistingUser = false;
        int isCurrentPosition = 0;

        for (int count = 0; count < User.length; count++) {

            if (User[count] == null) continue;

            if (User[count].getUsername().equals(username)) {
                isExistingUser = true;
                isCurrentPosition = count;
                break;
            }
        }

        User currentUser;

        if (!isExistingUser) {

            currentUser = new User(username);

            for (int count = 0; count < User.length; count++) {

                if (User[count] == null) {
                    User[count] = currentUser;
                    break;
                }
            }

            System.out.println("New user created!");

        } else {

            currentUser = User[isCurrentPosition];
            System.out.println("Welcome back " + currentUser.getUsername());
        }

        return currentUser;
    }

}
