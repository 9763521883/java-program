public class avgArr{
	public static void main(String args[]){
		int[] nums = {5,5,10};
		int sum = 0;
		int avg;
		for(int i=0;i<nums.length;i++){
			sum +=nums[i];
		}
		avg = sum/nums.length;
		System.out.print("Average of array:"+avg);
	}
}