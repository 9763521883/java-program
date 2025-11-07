import java.util.*;
class number{
	void setnum(){
		int a,b;
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter values for a and b :");
		a = sc.nextInt();
		b = sc.nextInt();
	}
}
class add extends number{
	void getadd(){
		float c;
		c = a+b;
		System.out.print("Addition of a and b :"+c);
	}
} 
public class numbermain{
	public static void main(String args[]){
		add a;
		a.setnum();
		a.getadd();
	}
}