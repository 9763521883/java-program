public class SortArr{
    public static boolean sortArr(int[] arr){
        
        boolean isSort;
       
        for(int i=0;i<arr.length-1;i++){
            
                if(arr[i]>arr[i+1]){
                return false;
            }
            
    }
    return true;
}
    public static void main(String[] args) {
        
        int[] arr={-1,2,4,-7};
        boolean result = sortArr(arr);

        if(result==true){
            System.out.println("Array is sorted");
        }else{
            System.out.println("Arrays is not sorted");
        }
    }
}