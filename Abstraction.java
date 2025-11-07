abstract class Animal{
	abstract void makeSound();
	void breathe(){
		System.out.println("Animal is breathing");
	}
}
class Dog extends Animal{
	
	void makeSound(){
		System.out.println("Dog barking");
	}
}

public class Abstraction{
	public static void main(String args[]){
		Animal a = new Dog();
		a.breathe();
		a.makeSound();
	}
}
