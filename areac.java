public class areac{
	int r;
	double ac;
	void getcircle(){
		r = 6;
		ac = 3.142*r*r;
		System.out.println("Area of circle:"+ac);
	}
	public static void main(String args[]){
		areac a = new areac();
		a.getcircle();
	}
}