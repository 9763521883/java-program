public class ArrSort{
	public static void main(String args[]){
		int[] arr = {1,3,2,4,5};
		int flag = 0;
		for(int i=0;i<arr.length;i++){
			for(int j=i+1;j<arr.length;j++){
				if(arr[i]<arr[j]){
					flag = 1;
				}else{
					flag = 2;
				}
				if(flag==1){
			System.out.print("Array is sorted");
		}else{
			System.out.print("Not Sorted");
		}
			}
		}
		
	}
}