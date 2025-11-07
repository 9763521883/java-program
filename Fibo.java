public class fibo{
	public static void main(String args[]){
		int p0=0;
		int p1=1;
		int sum=0;
		int n=5;
		for (int i=1;i<=n;i++){
			
			p0=p1;
			p1=sum;
			sum+=i;
		}			
		System.out.print("Sum is:"+i);

	}
}