import java.util.*;
public class SumOfDigit {
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
	    double num = sc.nextDouble();
		double rem = 0;
		double sum = 0;
		while(num !=0){
			rem = num %10;
			num /=10;
			sum = sum +rem;
			
		}
		System.out.print("The Sum of Digit is :"+sum);
	}
}