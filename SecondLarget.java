public class SecondLarget {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6};
        int first = arr[0];
        int second = arr[1];
        if(arr.length<2){
            System.out.println("Need at least 2 element");
        }else{
            for(int i=0;i<arr.length;i++){
                if(arr[i]>first ){

                    second = first;
                    first = arr[i];
                    
                }else if(arr[i]<first && arr[i]!=second){
                    second = arr[i];
                }
            }
            System.out.println(second);
        }
    }
}
