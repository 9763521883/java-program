import java.util.*;
class square{
	int a;
	double as;
	void setsquare(){
		Scanner sc = new Scanner(System.in);
	    System.out.print("Enter side of square:");
	    a = sc.nextInt();
	}
	void getsquare(){
		as = a*a;
		System.out.println("Area:"+as);
	}
}
public class area{
public static void main(String args[]){
	square s = new square();
	s.setsquare();
	s.getsquare();
}
}

	
	
	