class Construct{
	String brand;
	int model;
	int price;
	Construct(String brand,int model, int price){
		this.brand = brand;
		this.model = model;
		this.price = price;
	}
	void showDetails(){
		System.out.println(brand+" And Model is:"+model+" With Price "+price);
	}
}
public class Constructor{
	public static void main(String args[]){
		Construct c = new Construct("Redmi",5,10000);
		c.showDetails();
	}
}