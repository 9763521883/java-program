import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueProgram {
    public static void main(String[] args) {
        // PriorityQueue: Elements are ordered by priority (usually natural order).
        Queue<Integer> numbers = new PriorityQueue<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);

        System.out.println("PriorityQueue elements: " + numbers); // Note: internal storage order may vary

        // poll() retrieves and removes the head (the element with the highest priority/lowest value)
        while (!numbers.isEmpty()) {
            System.out.println("Polling (Highest Priority): " + numbers.poll());
        }
    }
}