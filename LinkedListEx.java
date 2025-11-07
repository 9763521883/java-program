
import java.util.LinkedList;

public class LinkedListEx {
    public static void main(String[] args) {
        LinkedList <String> ls = new LinkedList<>();
        ls.add("Java");
        ls.add("C++");
        ls.add("Python");

        System.out.println("LinkedList :"+ls);
        System.out.println("First elment :"+ls.getFirst());
        System.out.println("Last element :"+ls.getLast());
    }
}
