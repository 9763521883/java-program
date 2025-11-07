import java.util.HashMap;

public class HashMapE {
	public static void main(String args[]){
		
		HashMap<Integer, String> map1 = new HashMap<>();
		
		map1.put(1,"Aakash");
		map1.put(2,"Narasgonda");
		if(map1.containsKey(1)){
			System.out.println("key 1 is exists");
		}
		if(map1.containsValue("Aakash")){
			System.out.println("Value is exists");
		}
		map1.remove(1);
		System.out.println(map1);
		System.out.println(map1);
		System.out.println(map1.size());
		
		map1.put(2,"Patil");
		System.out.println(map1);
	}
}