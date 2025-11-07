import java.util.HashMap;

public class HashMapBasics {
    public static void main(String[] args) {
        
        // Create HashMap
        HashMap<Integer, String> map = new HashMap<>();
        
        // 1. Add elements using put()
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Cherry");
        map.put(4, "Date");
        
        // 2. Display HashMap
        System.out.println("HashMap: " + map);
        
        /*// 3. Get value by key
        String fruit = map.get(2);
        System.out.println("Key 2: " + fruit);
        
        // 4. Check if key exists
        if(map.containsKey(3)) {
            System.out.println("Key 3 exists!");
        }
        
        // 5. Check if value exists
        if(map.containsValue("Apple")) {
            System.out.println("Apple is in the map!");
        }
        
        // 6. Remove element
        map.remove(4);
        System.out.println("After removing key 4: " + map);
        
        // 7. Size of HashMap
        System.out.println("Size: " + map.size());
        
        // 8. Update value
        map.put(1, "Apricot");  // Updates existing key
        System.out.println("After update: " + map);*/
    }
}