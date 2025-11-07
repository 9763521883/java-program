
public class Snippets {

    public static int binarySearch(int[] nums, int target){
        int l = 0;
        int  r = nums.length - 1;
         target = 53;
        int mid = l + (r - l) / 2;
        if (mid == target) {
            System.out.println("Got imediate target");
        }
        for (int i = 0; i < nums.length; i++) {
            if (nums[mid] > target) {
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return 
    }
    public static void main(String[] args) {
        int nums[] = {13, 11, 52, 53, 63};
        int target = 53;
       int result = binarySearch(nums, target);
       System.out.println(result);
    }
}
