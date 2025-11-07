class person{
	void message(){
		System.out.println("Super class method");
	}
}
class student extends person{
	void message(){
		System.out.print("Sub class method");
	}
	void display(){
		super.message();
		message();
	}
}
public class person1{
	public static void main(String args[]){
		student s = new student();
		s.message();
	}
}