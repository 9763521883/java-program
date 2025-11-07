import java.util.*;
public class circle{
	double ac,r;
	void setCircle(){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Radius:");
		r = sc.nextInt();
	}
	void getCircle(){
		ac = 3.142 *r*r;
		System.out.println("Area of circle:"+ac);
	}
	public static void main(String args[]){
	circle c = new circle();
c.setCircle();
c.getCircle();
	}
}	
		