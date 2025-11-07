import java.util.Deque;
import java.util.LinkedList;

public class DequeProgram {
    public static void main(String[] args) {
        // Deque: Double-Ended Queue (can add/remove from both front and back).
        Deque<String> deck = new LinkedList<>();

        deck.addFirst("Card 1"); // Add to the front
        deck.addLast("Card 2");  // Add to the back
        deck.offerLast("Card 0"); // Safely add to the front

        System.out.println("Deque elements: " + deck);

        String first = deck.pollFirst(); // Remove and return the first element
        System.out.println("Removed first: " + first);
        
        String last = deck.peekLast(); // View the last element (does not remove)
        System.out.println("Last element (peek): " + last);
        System.out.println("Deque after polling: " +deck);
    }
}
