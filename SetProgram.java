import java.util.HashSet;
import java.util.Set;

public class SetProgram {
    public static void main(String[] args) {
        // Set: Collection of unique elements, no defined order.
        Set<Integer> uniqueNumbers = new HashSet<>();

        uniqueNumbers.add(10);
        uniqueNumbers.add(20);
        uniqueNumbers.add(10); // This duplicate is ignored
        uniqueNumbers.add(30);

        System.out.println("Set elements (duplicates removed): " + uniqueNumbers);
        System.out.println("Contains 20? " + uniqueNumbers.contains(20));

        uniqueNumbers.remove(10);
        System.out.println("Set after removing 10: " + uniqueNumbers);
    }
}