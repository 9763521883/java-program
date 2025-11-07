class car{
	String brand;
	int speed;
	car(String brand,int speed){
		brand = this.brand;
		speed = this.speed;
	}
	void carinfo(){
		System.out.print("Car name "+brand);
		System.out.print("Car speed "+speed+"km/hr");
	}
}
public class caroop{
	public static void main(String args[]){
		car c1= new car("BMW",80);
		c1.carinfo();
	}
}