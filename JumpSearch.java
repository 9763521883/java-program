public class JumpSearch{
	
		public static int jumpSearch(int[] arr, int target){
			int n = arr.length;
			int step = (int)Math.floor(Math.sqrt(n));
			int prev = 0;
			
			while(arr[Math.min(step,n)-1]<target){
				prev = step;
				step +=(int) Math.floor(Math.sqrt(n));
				if(prev>=n){
					return -1;
				}
			}
			while(arr[prev] < target){
				prev++;
				if(prev == Math.min(step,n)){
					return -1;
				}
			}
			if(arr[prev] == target){
				return prev;
			}
			return -1;
		}
		public static void main(String args[]){
			int[] arr = {0,1,2,3,4,5,6,7,8,9,10};
			int target = 7;
			System.out.println("Sorted array :");
			for(int num:arr){
				System.out.print(num+" ");
			}
			System.out.println();
			int result = jumpSearch(arr,target);
			
			if(result ==-1){
				System.out.println("Element "+target+"not found in array");
			}else{
				System.out.println("Element"+target+" found at index:"+result);
			}
		}
	}
