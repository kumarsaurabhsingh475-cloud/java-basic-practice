package locking;

public class LockingDemo {

    // 🔒 Object-level lock
    public synchronized void objectLevelLock(String msg) {
        System.out.println(Thread.currentThread().getName() + " entered object-level lock: " + msg);
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        System.out.println(Thread.currentThread().getName() + " exiting object-level lock: " + msg);
    }

    // 🔒 Class-level lock
    public static synchronized void classLevelLock(String msg) {
        System.out.println(Thread.currentThread().getName() + " entered class-level lock: " + msg);
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        System.out.println(Thread.currentThread().getName() + " exiting class-level lock: " + msg);
    }

    public static void main(String[] args) {
        LockingDemo obj1 = new LockingDemo();
        LockingDemo obj2 = new LockingDemo();

        // 🔁 Object-level lock test
        Thread t1 = new Thread(() -> obj1.objectLevelLock("obj1"));
        Thread t2 = new Thread(() -> obj1.objectLevelLock("obj1")); // same object
        Thread t3 = new Thread(() -> obj2.objectLevelLock("obj2")); // different object

        // 🔁 Class-level lock test
        Thread t4 = new Thread(() -> LockingDemo.classLevelLock("static-1"));
        Thread t5 = new Thread(() -> LockingDemo.classLevelLock("static-2"));

        // 🔥 Start threads
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }
}