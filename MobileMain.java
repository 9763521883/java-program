class Mobile{
	public int price;
	public String model;
	
	void name(String name){
		System.out.println("The name of the mobile brand is:"+name+"And Price :"+price);
	}
	void rating(int rate){
		System.out.println(" Phone got "+rate+" rating and Model Number is:"+model);
	}
}
public class MobileMain{
	public static void main(String args[]){
		
		Mobile m = new Mobile();
		m.price=15000;
		m.model="5";
		m.name("Redmi");
		m.rating(3);
	}
}