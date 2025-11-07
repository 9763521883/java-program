public class sumn{
	public static void main(String args[]){
		int n=5;
		int sum =0;
		int i=1;
		for( i=0;i<n;i++){
			if(i%2!=0){
				sum+=i;
				
			}
		}
		System.out.print("Sum of n number is:"+sum);
	}
}
