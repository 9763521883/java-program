import java.util.Map;
import java.util.TreeMap;

public class TreeMapProgram {
    public static void main(String[] args) {
        // TreeMap: Keys are sorted (naturally or by a Comparator).
        Map<Integer, String> scores = new TreeMap<>();
        
        scores.put(85, "Alice");
        scores.put(92, "Bob");
        scores.put(78, "Charlie");
        scores.put(95, "David");

        // The map prints in sorted order by key (score)
        System.out.println("Scores sorted by key (score): " + scores);
        
        // Map methods related to order
        System.out.println("Lowest score (key): " + scores.entrySet());
        //System.out.println("Entry with highest score: " + scores.entrySet()());
    }
} 