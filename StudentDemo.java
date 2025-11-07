class Student {
    String name;
    int roll;
    double marks;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
        System.out.println("Marks: " + marks);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Narasgonda";
        s1.roll = 101;
        s1.marks = 85.5;

        Student s2 = new Student();
        s2.name = "Vishwajeet";
        s2.roll = 102;
        s2.marks = 90.0;

        s1.display();
        s2.display();
    }
}
