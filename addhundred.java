import java.util.*;
public class addhundred{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a & b:");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c;
		c = a + b;
		if(c>100){
			System.out.print("Addition is:"+c);
		}
		else{
			System.out.print("Addition is less than hundread");
		}
	}
}