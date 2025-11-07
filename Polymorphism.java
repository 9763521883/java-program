class Animal{
	void sound(){
		System.out.println("Animal makes sound");
	}
	void sound(String type){
		System.out.println("Animal Sound :"+type);
	}
}
class Dog extends Animal{
	@Override
	void sound(String type){
		System.out.println("Dog Barking :"+type);
	}
}
public class Polymorphism{
	public static void main(String args[]){
		Animal a = new Animal();
		Dog d = new Dog();
		Animal b = new Dog();
		a.sound();
		a.sound("Generic");
		d.sound("loud");
		b.sound("Soft");
	}
}