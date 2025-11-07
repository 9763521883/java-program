public class max {
	public static void main(String args[]){
		int[] arr = {2,2,3,1,5,6,7,8};
		
		int max = arr[0];
		int min = arr[0];
		for(int i=0;i<=arr.length-1;i++){
			if(arr[i]>max){
				max = arr[i];
				
			}else if(arr[i]<min){
				min = arr[i];
			}
				
		}
		System.out.println("Maximum element is :"+max);
		System.out.print("Minimum element is :"+min);
	}
}