public class LeftRotArr{
	public static void main(String args[]){
		int a[] = {1,2,3,4};
		
		for(int i = a.length-1; i>0;i--){
			a[i] = a[i-1];
			System.out.print(a[i]);
		}
		
		
	}
}