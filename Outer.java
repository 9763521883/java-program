public class Outer{
	static int a = 10;
		   int b = 5;
	static class Inner{
		
		void show(){
			System.out.println("Shown error");
		}
	}
	public static void main(String args[]){
		Outer.Inner il = new Outer.Inner();
		il.show();
	}
}