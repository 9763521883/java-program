public class strpalindrome{
	public static void main(String args[]){
		String s = "ollo";
		String rev = "";
		for(int i=s.length()-1;i>=0;i--){
			rev += s.charAt(i);
		}
		if(rev.equals(s)){
			System.out.print("String is palindrome");
		}else{
			System.out.print("String is not palindrome");
		}
	}
}