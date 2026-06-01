package multithreading;

public class MultithreadingDemo {
    public static void main(String[] args) {
        /*
        MyTask task1 = new MyTask("Java");
        MyTask task2 = new MyTask("Node");*/

        MyTask task1 = new MyTask();
        MyTask task2 = new MyTask();

        task1.start();
        task2.start();
    }
}
