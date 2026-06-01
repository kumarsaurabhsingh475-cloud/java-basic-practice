package multithreading;

public class MyTask extends Thread {
/*

    private String title;

    public MyTask(String title) {
        this.title = title;
    }

    public MyTask() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
*/

    public static int count = 0;
/*
    @Override
    public void run() {
        System.out.println("My task started: " + title);
        count++;
        try {
            Thread.sleep(10);
        } catch (Exception e) {
            System.out.println("An exception occurred.");
        }
        System.out.println("My Task completed: " + title);
    }*/

    @Override
    public void run() {
        System.out.println("My task started: " + count);
        count++;
        System.out.println("My Task completed: " + count);
    }
}
