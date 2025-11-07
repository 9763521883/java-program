import java.util.*;
public class AreaTriangle{
	public static int AreaOfTriangle(int b, int h,double at){
	at = 0.5 * b * h;
	return at;
	}
	
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value of Base:");
		int a = sc.nextInt();
		System.out.println("Enter Value of Height:");
		int b = sc.nextInt();
		double t;
		AreaOfTriangle(a,b,t);
	}
}



