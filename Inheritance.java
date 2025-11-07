class Father {
	String name="Aakash";
	int age=23;
	void fName(){
		System.out.println("Father name:"+name);
	}
	void fAge(){
		System.out.println("Father age :"+age);
	}
}
class Child extends Father{
	void cName(){
		System.out.println("Child name :"+name);
	}
	void cAge(){
		System.out.println("Child age :"+age);
	}
}
public class Inheritance{
	public static void main(String args[]){
		Child c = new Child();
		c.fName();
		c.fAge();
		c.cName();
		c.cAge();
	}
}
