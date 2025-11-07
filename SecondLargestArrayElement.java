class SecondLargestArrayElement{
	public static void main(String args[]){
		int[] arr ={1,2,3,5,3,6};
		int first,second;
		
		if(arr[0]>arr[1]){
			first = arr[0];
			second = arr[1];
		}else if(arr[1]>arr[0]){
			first = arr[1];
			second = arr[0];
		}else{
			first = second = arr[0];
		}
		for(int i=2;i<=arr.length-1;i++){
			if(arr[i]>first){
				second = first;
				first = arr[i];
			}else if(arr[i]>second && arr[i]!=first){
				second = arr[i];
			}
		}
		if(first == second){
			System.out.print("All the array element is same.");
		}else{
			System.out.print("Second largest element should be:"+second);
		}
	}
}