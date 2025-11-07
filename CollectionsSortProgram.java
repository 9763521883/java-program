import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsSortProgram {
    public static void main(String[] args) {
        List<String> planets = new ArrayList<>();
        
        planets.add("Mars");
        planets.add("Earth");
        planets.add("Jupiter");
        planets.add("Venus");

        System.out.println("Unsorted List: " + planets);

        // Collections is a utility class for performing operations on collections
        Collections.sort(planets); 
        
        System.out.println("Sorted List (Alphabetical): " + planets);
        
        Collections.reverse(planets);
        System.out.println("Reversed List: " + planets);
    }
}