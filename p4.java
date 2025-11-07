public class p4{
	public static void main(String args[]){
		int a=0,b=1,i,c;
		System.out.println("Fibonacci series is:");
		System.out.println(a);
		System.out.println(b);
		for(i=0;i<8;i++){
			c = a+b;
			System.out.println(c);
			a = b;
			b = c;
		}
		
	}
}