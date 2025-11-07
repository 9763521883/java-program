public class SortDuplicate{
	public static void main(String args[]){
		int[] arr = {1,1,2,2,3,3,4,4,4};
		
		for(int i=0;i<arr.length-1;i++){
			for(int j=1;j<arr.length-1;i++){
				if(arr[j]!=arr[i-1]){
					arr[i] = arr[j];
					System.out.println(arr[j]);
				}
			}
		}
	}
}