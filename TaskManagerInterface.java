package manage;

import java.util.Scanner;

public interface TaskManagerInterface {

    void addTitle(User currentUser, int isCurrentPosition, Scanner sc);

    void listTask(User currentUser, Scanner sc);

    void update(User currentUser, Scanner sc);

    void delete(User currentUser, Scanner sc);
}