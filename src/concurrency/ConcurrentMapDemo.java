package concurrency;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentMapDemo {
    public static void main(String[] args) {
        // Step 1: Create a ConcurrentHashMap
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();

        // Step 2: Create multiple threads that update the map
        Runnable writerTask = () -> {
            for (int i = 1; i <= 5; i++) {
                String key = "Thread-" + Thread.currentThread().getId() + "-Key-" + i;
                map.put(key, i);
                System.out.println(Thread.currentThread().getName() + " put: " + key + " → " + i);
                try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
            }
        };

        // Step 3: Start threads
        Thread t1 = new Thread(writerTask);
        Thread t2 = new Thread(writerTask);
        Thread t3 = new Thread(writerTask);

        t1.start();
        t2.start();
        t3.start();

        // Step 4: Wait for threads to finish
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Step 5: Print final map content
        System.out.println("✅ Final Map Content:");
        map.forEach((key, value) -> System.out.println(key + " → " + value));
    }
}