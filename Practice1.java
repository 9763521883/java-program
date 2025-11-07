public class Practice1 {
    public static void main(String[] args) {
        int arr[] = {1, 2, 5, 8, 3};
        int target = 15;
        for(int i=0; i<arr.length; i++) {
            int sum = 0;
            for(int j=i; j<arr.length; j++) {
                sum += arr[j];
                if(sum == target) {
                    System.out.println("Subarray found from index " + i + " to " + j);
                }
            }
        }
    }
}
