public class BigOdd {
	public static void main(String args[]){
		int arr[] = {1,2,3,4,5,6};
		int BOdd = 0;
		
		for(int i=0;i<arr.length;i++){
			if(arr[i]%2==1){
				BOdd = arr[i];
			}
		}
		System.out.print(BOdd);
	}
}