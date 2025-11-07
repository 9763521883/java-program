
public class Array {

    public static int print(int[] arr, int i){
        for(i = 0;i<arr.length;i++){
            if(arr.length>=i){
                return i;
            }
            System.out.println(arr[i]);
            print(arr,i+1);
        }
        return arr[i];
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        
        
    }
}
