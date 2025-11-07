class Animal {
    void sound() {
        System.out.println("Some generic animal sound");
    }

    void type() {
        System.out.println("I am an animal");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Bark");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal a1 = new Animal();
        Animal a2 = new Dog();

        a1.sound();
        a1.type();

        a2.sound();
        a2.type();
	}
}