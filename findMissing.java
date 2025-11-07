public class findMissing{
	public static int findMissingXOR(int[] arr, int n) {
        int xor = 0;
        
        // XOR all numbers from 1 to n
        for (int i = 1; i <= n; i++) {
            xor ^= i;
        }
        
        // XOR all array elements
        for (int num : arr) {
            xor ^= num;
        }
        
        return xor; // Missing number
    }
	public static void main(String args[]){
		int arr1[] = {1,2,3,4,5,7,8,9};
		int length = arr1.length;
		findMissingXOR(arr1,length);
		for(int i=0;i<length;i++){
			System.out.println(arr1[i]);
		}
		
	}
}

