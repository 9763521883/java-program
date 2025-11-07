public class TernarySearch{
	public static int ternarySearch(int[] arr, int left, int right, int target){
		if(right >= left ){
			int mid1 = left + (right - left)/3;
			int mid2 = right - (right - left)/3;
			
			if(arr[mid1]==target){
				return mid1;
			}
			if(arr[mid2]==target){
				return mid2;
			}
			if(target<arr[mid1]){
				return ternarySearch(arr,left, mid1-1, target);
			} 
			if(target >arr[mid2]){
				return ternarySearch(arr, mid2+1, right, target);
			}
			return ternarySearch(arr, mid1+1, mid2-1,target);
		}
		return -1;
	}
	
		public static void main(String args[]){
			int[] arr = {1,2,3,4,5,6,7,8,9,10};
			int target = 7;
			
			System.out.println("Sorted Array:");
			for(int num:arr){
				System.out.print(num+" ");
			}
			System.out.println();
			
			int result = ternarySearch(arr, 0, arr.length - 1, target);
			
			if(result == -1){
				System.out.println("Element "+target+" not found in array");
			}else{
				System.out.println("Element "+target+" found at index:"+result);
			}
		}
	}
