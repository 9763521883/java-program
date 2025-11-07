public class minArr{
	public static void main(String args[]){
		int[] nums = {3,4,5,3,5,6,};
		int min = nums[0];
		for(int i=1;i<nums.length;i++){
			if(nums[i]<nums[0]){
				min = nums[i];
			}
		}
		System.out.print("Minimum array element:"+min);
	}
}