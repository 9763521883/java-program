class fact{
	int no,fact;
	fact(int pno,int pfact){
		no = pno;
		fact = pfact;
	}
	int no(){
		return no;
	}
	int fact(){
		return fact;
	}
	void getfact(){
		for(int i=1;i<=no;i++){
			fact *=i;
		}
		System.out.print(fact);
	}
}
public class fact1{
	public static void main(String args[]){
		fact f = new fact(5,1);
	}
}