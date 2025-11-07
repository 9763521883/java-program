public class evenArr{
	public static void main(String args[]){
		int arr[] = {1,2,3,4,5,6,7};
		int Evencount = 0;
		int Oddcount = 0;
		for(int i=0;i<=arr.length-1;i++){
			if(arr[i]%2==0){
				Evencount++;
			}
		}
		System.out.print("Total even elment is:"+Evencount);
		
		for(int i=0;i<=arr.length-1;i++){
			if(arr[i]%2==1){
				Oddcount++;
			}
		}
		System.out.print("Total odd elment is:"+Oddcount);
	}
}