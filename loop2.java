public class loop2{
	public static void main(String args[]){
		int p0=0,p1=1;
		int n = 5;
		int sum;
		for(int i=1;i<=n;i++){
			sum +=i;
			p0=sum;
			sum=p1;
			System.out.println("Sum:"+sum);
		}
		
	}
}