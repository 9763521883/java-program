import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorProgram {
    public static void main(String[] args) {
        List<String> items = new ArrayList<>();
        items.add("Pencil");
        items.add("Eraser");
        items.add("Pen");
        items.add("Marker");

        Iterator<String> iterator = items.iterator();
        
        System.out.println("List before removal: " + items);
        
        // Use Iterator to safely iterate and remove
        while (iterator.hasNext()) {
            String item = iterator.next();
            if (item.equals("Eraser")) {
                iterator.remove(); // Safe removal during iteration
            }
        }

        System.out.println("List after removing 'Eraser' using Iterator: " + items);
    }
}