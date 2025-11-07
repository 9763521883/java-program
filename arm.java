public class arm{
	public static void main(String args[]){
		int no,a,b,c;
		no = 157;
		a = no%10;
		b = (no%100)/10;
		c = no/100;
		
		if(no==(a*a*a)+(b*b*b)+(c*c*c)){
			System.out.print("armstrong number");
		}
		else{
			System.out.print("not armstrong");
		}
		
	}
}