public class RemoveDuplicates{
	public static int RmD(int[] nums){
		if(nums.length==0){
			return 0;
		}
		int WI = 1;
		for(int i=1;i<nums.length;i++){
			if(nums[i] != nums[i-1]){
				nums[WI] = nums[i];
				WI++;
			}
		}
		return WI;
	}
	public static void print(int[] nums, int length){
		for(int i=0;i<length;i++){
			System.out.print(nums[i]+" ");
		}
		System.out.println();
	}
	public static void main(String args[]){
		
		int[] nums1 = {1,2,3,4,5,6,6,7,7};
		
		System.out.println("Original Array:");
		print(nums1,nums1.length);
		
		int newLength = RmD(nums1);
		
		System.out.println("Array after Removing Duplicates:");
		print(nums1,newLength);
	}
}