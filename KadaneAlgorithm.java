public class KadaneAlgorithm {
	public static void main(String args[]){
		int[] arr = {-1,-2,-3,5,-3,7,-2,8};
		int maxSum = kadaneMaxSum(arr);
		System.out.println("Maximum subarray sum :"+maxSum);
	}
	public static int kadaneMaxSum(int[] arr){
		int maxSoFar = arr[0];
		int maxEndingHere = arr[0];
		
		for(int i = 1; i < arr.length; i++){
			maxEndingHere = Math.max(arr[i],maxEndingHere + arr[i]);
			maxSoFar = Math.max(maxSoFar, maxEndingHere);
		}
		return maxSoFar;
	}
}