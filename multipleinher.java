class A {
    void show() {
        System.out.println("Class A");
    }
}

class B {
    void show() {
        System.out.println("Class B");
    }
}

// ❌ Compilation Error: Class can't extend multiple classes
class C extends A, B { }

public class Main {
    public static void main(String[] args) {
        C obj = new C();  // हे काम करणार नाही
    }
}
