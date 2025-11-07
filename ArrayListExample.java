import java.util.ArrayList;
public class ArrayListExample{
    public static void main(String[] args) {
        ArrayList <String> al = new ArrayList<>();
        al.add("Java");
        al.add("C++");
        al.add("Python");
        
        System.out.println("ArrayList :"+al);
        al.remove(2);
        System.out.println("After removal :"+al);

    }
}