import java.util.*;

public class armstrong{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any three digit number:");
		int no = sc.nextInt();
		int a,b,c;
		a = no%10;
		b = (no%100)/10;
		c = no/100;
		if(no==(a*a*a)+(b*b*b)+(c*c*c)){
			System.out.print("Number is armstrong");
		}
		else{
			System.our.println("Number is not armstrong");
		}
	}
}