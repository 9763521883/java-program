import java.util.HashMap;

public class TwoSumDay1 {
   public static int TwoSum(int[] nums, int target){
    HashMap<Integer,Integer> map = new HashMap<>();
    for(int i=0;i<nums.length;i++){
        int complement = target - nums[i];

        if(map.containsKey(complement)){
            System.out.println(map.get(complement)+" "+i);
        }else{
            map.put(nums[i],i);
        }
    }
    return 0;
   }
   public static void main(String[] args) {
    int[] arr = {7,2,3,1,6};
    int hit = 9;
    TwoSum(arr, hit);
   }
}
