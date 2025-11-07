public class StrPalidrome {
	public static void main(String args[]){
		String str = "Hello";
		String Reverse = "";
		for(int i=str.length()-1;i>=0;i--){
			Reverse += str.charAt(i);
			
		}
		
		System.out.println(Reverse);
	}
}