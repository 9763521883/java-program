import java.util.HashSet;
import java.util.Set;

public class ContainesDup {
        public static boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (!set.add(num)) return true;
        }
        return false;
    }
    public static void main(String[] args) {
        int[] nums = {1,1,2,3,4,5,5,6,7};
        
         containsDuplicate(nums);
        System.out.println(nums[num]);
    }

}
