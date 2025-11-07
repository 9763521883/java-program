import java.util.*;
public class reverse{
	public static void main(String args[]){
		int no,a,b,rev;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any three digit:");
		no = sc.nextInt();
		
		a = no%10;
		b = no/10;
		
		rev = a*10+b;
		
		
		System.out.println("reverse is :"+rev);
	}
}