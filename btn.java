public class Snippet{
	public static void main(String args[]){
		int x = 8;
		int y = x++ + ++x + x++ + x++ + ++x + x++;
		System.out.print(y);
	}
}