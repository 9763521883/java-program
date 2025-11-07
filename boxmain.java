class box{
	int b,h,d;
	double v;
	box(){
		b=2;
		h=4;
		d=6;
		v=b*h*d;
		System.out.println("Volume of Box ="+v);
	}
}
public class boxmain{
	public static void main(String args[]){
		box m = new box();
	}
}