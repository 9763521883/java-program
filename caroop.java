class car{
	String brand;
	int speed;
	car(String brand,int speed){
		this.brand = brand;
		this.speed = speed;
	}
	void carinfo(){
		System.out.println("Car name "+brand);
		System.out.println("Car speed "+speed+"km/hr");
	}
}
public class caroop{
	public static void main(String args[]){
		car c1= new car("BMW",80);
		c1.carinfo();
	}
}