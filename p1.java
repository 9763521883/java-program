public class p1{
	public static void main(String args[]){
		int num = 9;
		int res = num ^ num<<1;
		int a = res++ + ++ res + 9;
		int b = a++ + ++a & num + res<<1;
		System.out.print(b);
	}
}