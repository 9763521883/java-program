class rect{
	int l, w;
	float ar;
	rect(int pl, int pw){
		l = pl;
		w = pw;
		ar = l * w;
		System.out.println("Area of rectangle :"+ar);
	}
}
public class crect{
	public static void main (String args[]){
		rect r = new rect(4,5);
	}
}
	