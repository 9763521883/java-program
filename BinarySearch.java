public class BinarySearch{
	public static int binarySearch(int[] arr, int target){
		int left = 0;
		int right = arr.length - 1;
		
		while(left <= right){
			int mid = left + (right - left)/2;
			
		//check if target is at mid
		if(arr[mid]==target){
			return mid;
		}
		//if target is greater, ignore left half
		if(arr[mid]<target){
			left = mid + 1;
		}
		//if target is smaller, ignore right half
		else{
			right = mid - 1;
		}
		}
		return -1;
	}
	public static void main(String[] aakash){
		int[] arr = {11,12,22,23,45,52,52,12};
		int target = 45;
		System.out.println("Sorted array :");
		for(int num : arr){
			System.out.print(num + " ");
		}
		System.out.println();
		
		int result = binarySearch(arr, target);
		
		if(result == -1){
			System.out.println("Element "+target+" not found in array");
		}else{
			System.out.println("Element "+target+"found at index:"+result);
		}
	}
}