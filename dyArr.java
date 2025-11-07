import java.util.Scanner;

public class dyArr{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of the array:");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		System.out.println("Enter " +n+ "elements :");
		
		for(int i=0;i<n;i++){
			arr[i] = sc.nextInt();
		}
		
		int maxArr = arr[0];
		for(int i=0;i<arr.length;i++){
			if(maxArr<arr[i]){
				maxArr = arr[i];
			}
		}
		System.out.print("Maximum element is :"+maxArr);
	}
}
