public class RemoveDuplicate{
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int i = 1;

        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[i - 1]) {
                nums[i] = nums[j];
                i++;
            }
        }

        return i;        
    }
    public static void main(String args[]){
        int[] nums = {1,1,2,2,3,3,4,4,5};
        RemoveDuplicate rm = new RemoveDuplicate();
        int result = rm.removeDuplicates(nums);
        System.out.print(result);

    }
}
