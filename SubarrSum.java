public class SubarrSum{
	public static void main(String args[]){
		int[] arr = {1,4,20,3,5};
		int k = 23;
		findSubarraySum(arr,k);
	}
	public static void findSubarraySum(int[] arr, int k){
		int sum = 0;
		int[] prefixSum = new int[arr.length + 1];
		prefixSum[0] = 0;
		for( int i = 0; i < arr.length; i++){
			sum += arr[i];
			prefixSum[i + 1] = sum;
			
		}
		for( int i = 0; i < prefixSum.length; i++){
			for ( int j = i + 1; j < prefixSum.length;j++){
				if( prefixSum[j] - prefixSum[i] == k){
					System.out.println("Subarray from "+i+" to "+ (j-1));
				}
			}
		}
		
	}
}