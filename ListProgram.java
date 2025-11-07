import java.util.ArrayList;
import java.util.List;

public class ListProgram {
    public static void main(String[] args) {
        // List: Ordered collection, allows duplicates, index-based access.
        List<Integer> list = new ArrayList<>();
        
        list.add(1);
        list.add(2);
        list.add(3); // Duplicate allowed
        
        System.out.println("List elements: " + list);
        System.out.println("Element at index 1: " + list.get(1));
        
        list.remove(2); // Remove by index
        System.out.println("List after removing index 2: " +list);
    }
}