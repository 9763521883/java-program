class Max{
	public static void main(String args[]){
		int[] arr = {1,2,3,4,5,6,7,8};
		
		int max;
		
			
			if(arr[0]>arr[1]){
				max = arr[0];
			}else if(arr[0]<arr[1]){
				max = arr[1];
			}else if(arr[0]==arr[1]){
				max = arr[0];
			}
		for(int i=0;i<=arr.length;i++){
			if(arr[i]>max){
				max = arr[i];
				System.out.print("Maximum element is :"+max);
			}
		}
	}
}