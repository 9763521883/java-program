import java.util.*;
public class ReverseArray {
	public static void Array(int[] arr,int size){
		arr = new int[size];
		
		Scanner sc  = new Scanner(System.in);
		for(int i=0;i<arr.length;i++){
			arr[i] = sc.nextInt();
		}
		for(int i=0;i<arr.length;i++){
			System.out.println(arr[i]);
		}
		for(int i=arr.length;i>=0;i--){
			System.out.println("Reversed array :"+arr[i]);
		}
		
	}
	public static void main(String args[]){
		
	
	}
}