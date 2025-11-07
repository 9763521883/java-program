import java.util.*;
public class AreaOfCircle{
	public static double circleArea(double radius){
		final double pi = 3.142;
		double area = pi * (radius * radius);
		System.out.println("Area of circle:"+area);
		return area;
	}
	public static void main(String args[]){
		System.out.println("Enter radius:");
		Scanner sc = new Scanner(System.in);
		
		int r = sc.nextInt();
		
		circleArea(r);
		
	}
}