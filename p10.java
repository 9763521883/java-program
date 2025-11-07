class triangle{
	int b,h;
	double at;
	triangle(int pb,int ph){
		b = pb;
		h = ph;
		at = 0.5*b*h;
		System.out.print("Area of triangle="+at);
	}
}
public class p10{
	public static void main(String args[]){
		triangle t = new triangle(6,3);
	}
}