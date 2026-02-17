package manage;

public class User implements UserInterface{

    private String username;
    private Task[] taskArray = new Task[10];


    public User(String username) {
        this.username = username;
    }

    public User() {

    }


    public String getUsername() {
        return username;
    }


    public Task[] getTaskArray() {
        return taskArray;
    }

   
    public void setTaskArray(Task[] taskArray) {
        this.taskArray = taskArray;
    }
}
