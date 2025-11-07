import java.util.*;
public class PrimeCheck{
	public static boolean isPrime(int n){
		if (n<=1) return false;
		for(int i=2;i*i<=n;i++){
			if(n%i==0)return false;
			}
		return true;
	}
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int no;
	    System.out.println("Enter a number :");
		no = sc.nextInt();
		if(isPrime(no)){
			System.out.println(no+"Is prime");
		}
		else{
			System.out.println(no+"Is non prime");
		}
	}
}