public class InterpolationSearch{
	public static int interpolationSearch(int[] arr,int target){
		int low = 0;
		int high = arr.length-1;
		
		while(low<=high && target>=arr[low] && target <= arr[high]){
			if(low==high){
				if(arr[low]==target){
					return low;
				}
				return -1;
			}
			int pos = low + ((target - arr[low]) * (high - low))/(arr[high]-arr[low]);
			
			if(arr[pos]==target){
				return pos;
			}
			if(arr[pos]<target){
				low = pos + 1;
			}
			else{
				high = pos - 1;
			}
		} 
		return -1;
	}
	public static void main(String args[]){
		int[] arr = {10,20,30,40,50,60,70,80,90,100};
		int target = 70;
		
		System.out.println("Sorted Array:");
		for(int num:arr){
			System.out.print(num+" ");
		}
		System.out.println();
		int result = interpolationSearch(arr,target);
		if(result==-1){
			System.out.println("Element "+target+" not found in array");
		}else{
			System.out.println("Element "+target+" found at index:"+result);
		}
	}
}