public class SquareNum1{
	public static void main(String args[]){
		
		int nums[] ={1,2,3,4,5,6,8};
        int n = nums.length+1;
       
        int total = n*(n+1)/2;
        int result = 0;
        int sum = 0;

        for(int i=0;i<nums.length;i++){
            sum +=nums[i];
        }
        result = total - sum;
        System.out.println("Missing number is :"+result);


		
	}
}