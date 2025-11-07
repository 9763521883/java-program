public class LeftRotateByOne {

    // Method to left rotate array by one position
    public static void leftRotateByOne(int[] nums) {
        if (nums.length == 0) return;

        int first = nums[0];  // store first element

        // shift elements one by one
        for (int i = 0; i < nums.length - 1; i++) {
            nums[i] = nums[i + 1];
        }

        // put first element at last
        nums[nums.length - 1] = first;
    }

    // Utility method to print array
    public static void printArray(int[] nums) {
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};

        System.out.print("Original array: ");
        printArray(nums);

        leftRotateByOne(nums);

        System.out.print("After left rotate by one: ");
        printArray(nums);
    }
}
