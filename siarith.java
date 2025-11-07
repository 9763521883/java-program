class add{
	int a , b , c;
	void getadd(){
		a = 5;
		b =10;
		c = a + b;
		System.out.println("Addition :"+c);
	}
}
class sub extends add{
	void getsub(){
		c = a - b;
		System.out.print("Subtractio:"+c);
	}
} 

public class siarith{
	public static void main(String args[]){
		sub s = new sub();
		s.getadd();
		s.getsub();
	}
}
		