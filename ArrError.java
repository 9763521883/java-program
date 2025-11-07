import java.util.*;
public class ArrError {
	public static void main(String args[]){
		try{
			Scanner sc = new Scanner(System.in);
			int[] num = {1,2,3};
			
			for(int i=0;i<=num.length+1;i++){
				System.out.println(i);
			}
		}
		catch(Exception e){
			System.out.println("not in range");
		}
	}
}