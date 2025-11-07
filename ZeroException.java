import java.util.*;
public class ZeroException {
	public static void main(String args[]){
			try{
				Scanner sc = new Scanner(System.in);
			    System.out.println("Enter a number :");
				int num = sc.nextInt();
			}
			catch(Exception e){
				System.out.println("Invalid input");
			}
		
	}
}