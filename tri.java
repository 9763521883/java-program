class triangel{
	int b,h;
	double at;
	triangel(){
		b = 5;
		h = 10;
		at = 0.5*b*h;
		System.out.println("Area of triangel ="+at);
	}
}
public class tri{
	public static void main(String args[]){
		triangel t = new triangel();
	}
}