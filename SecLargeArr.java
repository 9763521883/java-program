class SecLargeArr{
	public static void main(String args[]){
		int[] arr = {3,4,2,7,5,7,3};
		
		if(arr.length<2){
			System.out.println("Array should have at least two element");
			return;
		}
		int first,second;
		if(arr[0]>arr[1]){
			first = arr[0];
			second = arr[1];
		}else if(arr[0]<arr[1]){
			first = arr[1];
			second = arr[0];
		}else{
			first = second = arr[0];
		}
		for(int i=2;i<arr.length;i++){
			if(arr[i]>first){
				 
				second = first;
				first = arr[i];
			}else if(arr[i]>second && arr[i]!=first){
				second = arr[i];
			}
		}
		if(first == second){
			System.out.println("All the element should be same");
		}else{
			System.out.print("Second largest element is:"+second);
		}
	}
}