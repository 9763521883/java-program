public class EvenOdd {
	public static void main(String args[]) {
		int num[] = {1,2,3,4,5,6,7,8,9};
		int even = 0;
		
		int odd = 0;
		
		for(int i=0;i<num.length;i++){
			if(num[i]%2==0){
				System.out.print(num[i]);
				System.out.println();
			}else if(num[i]%2==1){
				System.out.print(num[i]);
				
			}
		}
		
		
	}
}