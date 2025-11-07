import java.util.*;

public class even{
	public static void main(String args[]){
		int no;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any number :");
		no = sc.nextInt();
		if(no%2==0){
			System.out.print("number is even");
		}
			else{
				System.out.print("number is not even");
			}
		
	}
}
