public class leetcode1 {
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};  // input array
        int target = 15;              // target sum

        int[] result = twoSum(nums, target);  // call method

        if (result.length == 2) {
            System.out.println("Indices: " + result[0] + ", " + result[1]);
        } else {
            System.out.println("No solution found.");
        }
    }

    // Brute-force method to find two indices
    public static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};  // found pair
                }
            }
        }
        return new int[]{};  // no pair found
    }
}
