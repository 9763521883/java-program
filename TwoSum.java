import java.util.HashMap;

public class TwoSum {
    public static void main(String args[]) {
        
        int arr[] = {1, 2, 3, 4, 5, 6, 7};
        int target = 5;
        
        HashMap <Integer,Integer> map = new HashMap<>();
		
		for(int i=0;i<arr.length;i++){
			int compliment = target - arr[i];
			if(map.containsKey(compliment)){
				System.out.println(map.get(compliment)+" "+i);
			}
			map.put(arr[i],i);
		}
    }
}