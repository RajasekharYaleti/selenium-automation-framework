package CollectionExamples;

import java.util.*;

public class PriorityQueueExample {
    public static void main(String[] args) {
        Queue<Integer> pq = new PriorityQueue<>();
        pq.add(10);
        pq.add(5);
        pq.add(20);
        
        System.out.println("PriorityQueue: " + pq);
        
        System.out.println("Poll: " + pq.poll());
        System.out.println("After poll: " + pq);   // The method poll() does two things:
                                                  // It retrieves the element at the front of the queue.
                                                  // It removes the element from the queue, so it will no longer be in the queue after this 
        
    }
}