import java.util.*;

public class arr1{
	public static void main(String args[]){
		int a,b;
		Scanner sc = new Scanner(System.in);
		a = sc.nextInt();
		b = sc.nextInt();
		String[] words={" ","one","two","three","four","five","six","seven","eight","nine"};
		for(int i=a;i<=b;i++){
			if(i>=1 && i<=9){
				System.out.println(words[i]);
			}
		else if(i%2==0){
			System.out.println("Even");
		}else{
			System.out.println("Odd");
		}
		}
	}
}
