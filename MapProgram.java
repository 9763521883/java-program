import java.util.HashMap;
import java.util.Map;

public class MapProgram {
    public static void main(String[] args) {
        // Map: Stores unique keys mapped to values.
        Map<String, String> capitalCities = new HashMap<>();

        capitalCities.put("France", "Paris");
        capitalCities.put("Japan", "Tokyo");
        capitalCities.put("Germany", "Berlin");
        
        System.out.println("Map elements: " + capitalCities);
        
        String capitalOfFrance = capitalCities.get("France");
        System.out.println("Capital of France: " + capitalOfFrance);

        capitalCities.put("France", "New Paris"); // Keys are unique, so this updates the value
        System.out.println("Map after update: " + capitalCities);

        capitalCities.remove("Japan");
        System.out.println("Map after removal: " + capitalCities);
    }
}