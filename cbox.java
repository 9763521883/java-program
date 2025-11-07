class box{
	int b,h,d;
	double v;
		box(){
			b = 2;
			h = 5;
			d = 7;
			v = b * h * d;
			System.out.println("Volume of box = "+v);
		}
}
public class cbox{
	public static void main(String args[]){
		box b = new box();
	}
}