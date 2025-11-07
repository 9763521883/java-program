class Triangle{
	double b,h;
	Triangle(double pb,double ph){
		b = pb;
		h = ph;
		double at = 0.5 * b * (h);
		System.out.println("Area of Triangle:"+at);
	}
	Triangle(){
		
	}
}
public class TriangleMain{
	public static void main(String args[]){
		Triangle t = new Triangle(8,6);
		//Triangle t1 = new Triangle();
	}
}