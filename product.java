import java.util.*;

class prod{
	String productName="Soap";
	int price;
	int quantity;
	int totalcost;
	void totalcost(){
		System.out.print("Product name :"+productName);
		Scanner sc = new Scanner(System.in);
		System.out.print("Product Price:"+price);
		price = sc.nextInt();
		System.out.print("Product Quantity:"+quantity);
		quantity = sc.nextInt();
		totalcost = price * quantity;
		System.out.println("Total cost of the product:"+totalcost);
	}
}
public class product{
	public static void main(String args[]){
		prod p = new prod();
		p.totalcost();
	}
}
		