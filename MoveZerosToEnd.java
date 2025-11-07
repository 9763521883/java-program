public class MoveZerosToEnd {

    // Method 1: Two-pointer approach (most efficient)
    public static void moveZerosToEnd(int[] nums) {
        int writeIndex = 0; // Position to write next non-zero element

        // Move all non-zero elements to the front
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[writeIndex] = nums[i];
                writeIndex++;
            }
        }

        // Fill remaining positions with zeros
        while (writeIndex < nums.length) {
            nums[writeIndex] = 0;
            writeIndex++;
        }
    }

    // Utility method to print array
    public static void printArray(int[] nums) {
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Test case 1: Mixed zeros and non-zeros
        System.out.println("Test Case 1: Mixed array");
        int[] nums1 = {0, 1, 0, 3, 12};
        System.out.print("Original array: ");
        printArray(nums1);

        moveZerosToEnd(nums1);
        System.out.print("After moving zeros to end: ");
        printArray(nums1);

        System.out.println("\n" + "=".repeat(50) + "\n");
    }
}
