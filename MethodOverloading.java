class calcultor{
	int add(int a, int b){
		return a + b;
	}
	double add(double a, double b){
		return a + b;
	}
	int add(int a , int b , int c){
		return a + b + c;
	}
}
public class MethodOverloading{
	public static void main(String args[]){
		calcultor c = new calcultor();
		System.out.println(c.add(4,5));
		System.out.println(c.add(4.3,5.6));
		System.out.println(c.add(3,4,6));
	}
}