public class NumPalindrome {
	public static void main(String args[]){
		
		int num = 11;
		int temp = num;
		int rem = 0;
		int reversed = 0;
		
		while(temp!=0){
			rem = num%10;
			
			reversed = reversed * 10 + rem;
			temp = num/10;
			
		}
		
		
		System.out.print(reversed);
		/*if( reversed == num){
			
			System.out.print("Number is palindrome");
		}else{
			System.out.print("Number is not palindrome");
		}*/
	}
}
		