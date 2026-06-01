package dsa;

import java.util.Collection;
import java.util.Collections;
import java.util.PriorityQueue;

public class PriorityQueueTestExample {

    public static void main(String[] args) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.add(10);
        minHeap.add(20);
        minHeap.add(10);
        minHeap.add(60);
        minHeap.add(70);
        minHeap.add(1);

        Integer smallest = minHeap.peek();
        System.out.println(smallest); // returns the smallest from the minHeap



        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.add(10);
        maxHeap.add(20);
        maxHeap.add(10);
        maxHeap.add(60);
        maxHeap.add(70);
        maxHeap.add(1);

        Integer largest = maxHeap.peek();
        System.out.println(largest); // returns the largest from the minHeap

    }
}
