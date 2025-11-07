public class ExponentialSearch{
	public static int binarySearch(int[] arr, int left, int right, int target){
		while(left<=right){
			int mid = left + (right - left)/2;
			
			if(arr[mid]==target){
				return mid;
			}
			if (arr[mid]<target){
				left = mid + 1;
			}else{
				right = mid-1;
			}
		}
		return -1;
	}
	public static int exponentialSearch(int[] arr, int target){
		int n = arr.length;
		
		if(arr[0]==target){
			return 0;
		}
		int i = 1;
		while(i<n && arr[i]<=target){
			i*=2;
		}
		return binarySearch(arr,i/2,Math.min(i,n-1),target);
	}
		public static void main(String args[]){
			int[] arr = {3,4,5,6,23,52,63};
			int target = 52;
			
			System.out.println("Sorted array:");
			for(int num:arr){
				System.out.print(num+" ");
			}
			System.out.println();
			
			int result = exponentialSearch(arr,target);
			
			if(result==-1){
				System.out.println("Element "+target+" nto found in array");
			}else{
				System.out.println("Element "+target+" found at index:"+result);
			}
		}
	
}