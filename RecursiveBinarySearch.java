public class RecursiveBinarySearch{
	public static int binarySearchRecursive(int[] arr,int target, int left, int right){
		if(left>right){
			return  -1;
		}
		int mid = left + (right - left)/2;
		
		if(arr[mid] == target){
			return mid;
		}
		
		if(arr[mid]>target){
			return binarySearchRecursive(arr,target,left,mid-1);
		}
		return binarySearchRecursive(arr,target,mid+1,right);
	}
	public static void main(String args[]){
		int[] arr = {12,14,51,132,51,51,123};
		int target = 51;
		
		System.out.println("Sorted array:");
		for(int num :arr){
			System.out.print(num+" ");
		}
		System.out.println();
		int result = binarySearchRecursive(arr, target,0,arr.length-1);
		
		if(result == -1){
			System.out.println("Element "+ target +" not found in array");
		}else{
			System.out.println("Element "+ target +"found at index:"+result);
		}
	}
}