public class oddArr{
	public static void main(String args[]){
		int[] nums = {2,4,5,7,8,3,1};
		int count = 0;
		int num = 7;
		
		for(int i = 0 ; i < num; i++){
			if(nums[i]%2==0){
				count++;
			}
		}
		if(count==2){
		System.out.print("Prime");
		}
		else{
			System.out.print("hello");
		}
		
	}
}