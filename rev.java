import java.util.*;
public class rev{
	public static void main(String agrs[]){
		int no;
		int a,b,c,rev;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any three digit number:");
		no = sc.nextInt();
		if(no<=99){
			System.out.print("Please enter three digit number");
		}
		else if(no>999){
			System.out.print("Please enter three digit number");
		}
		else{
	    
		a = no%10;
		b = (no%100)/10;
		c = no/100;
		rev = a*100+b*10+c;
		System.out.print(rev);
		}
	}
}
		