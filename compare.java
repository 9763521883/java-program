import java.util.*;

public class prime{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number :");
		int num=sc.nextInt();
		for(int i=2;i*i<=num;i++){
			if(num%i==0){
				System.out.print(num+" Is Prime");
			}
		}
	}
}