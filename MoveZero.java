public class MoveZero{
	public static void MoveZero(int[] nums){
		int WriteIndex = 0;
		
		for(int i=0;i<nums.length;i++){
			if(nums[i] != 0){
				nums[WriteIndex] = nums[i];
				WriteIndex++;
				
			}
		}
			while(WriteIndex < nums.length){
				nums[WriteIndex] = 0;
				WriteIndex++;
			}
		}
	
	
		public static void printArr(int[] nums){
			for(int i=0;i<nums.length;i++){
				System.out.print(nums[i]+" ");
			}
			System.out.println();
		}
		public static void main(String args[]){
			int[] nums1 = {2,0,2,0,3,2,1};
			
			System.out.print("Original Array :");
			printArr(nums1);
			
			MoveZero(nums1);
			System.out.print("After :");
			printArr(nums1);
		
		}
}

	