import java.util.*;

public class prime2{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter low value :");
		int low = sc.nextInt();
		System.out.print("Enter high value :");
		int high = sc.nextInt();
		for (int n=low;n<=high;n++){
			int count=0;
		
		for (int i=2;i*i<=n;i++){
			if(n%i==0){
				count++;
				break;
			}
		}
		if(count==0){
			System.out.println(n);
		}
		}
	}
}
