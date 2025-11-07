import java.util.Scanner;

public class profit{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the cost price :");
		int cp = sc.nextInt();
		System.out.println("Enter the selling price :");
		int sp = sc.nextInt();
		if(cp>sp){
			int loss = cp - sp;
			System.out.println("You incurred a loss "+loss);
		}else{
			int profit = sp - cp;
			System.out.print("You made a profit "+ profit);
		}
	}
}