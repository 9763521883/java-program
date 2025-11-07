class Rect{
	double l=5;
	double w=5;
	double ar;
	
	void calculateArea(){
		ar = l*w;
		System.out.println("Area of rectangle :"+ar);
	}
}
public class Rectangle{
	public static void main(String args[]){
		Rect r = new Rect();
		r.calculateArea();
	}
}
		