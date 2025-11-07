public class arrliserch{
	public static void main(String args[]){
		int arr[]={1,3,5,6,2,4};
		int item =5;
		int len = sizeof(arr)/sizeof(arr[0]);
		for (int i=0;i<len;i++){
			if(i==item){
				System.out.println(+item+"found at index"+i);
			}else{
				System.out.println("Not found");
			}
	}
	}
}