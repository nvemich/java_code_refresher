import java.time.chrono.MinguoChronology;
import java.util.Collections;
import java.util.PriorityQueue;

public class PriorityQueue_test {
    public static void main(String[] args) {
                // Default Min-Heap (Smallest first)
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.add(10);
        minHeap.add(20);
        minHeap.add(30);
        minHeap.add(4);
        minHeap.add(5);
   //     System.out.println(minHeap.peek());
        System.out.println(minHeap.poll()); // Output: 5
        System.out.println(minHeap.poll()); 
        System.out.println(minHeap.poll());



        // Custom Max-Heap (Largest first)
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.add(10);
        maxHeap.add(20);
 //       System.out.println(maxHeap.poll()); // Output: 20


    }
}
