
import java.util.ArrayList;
import java.util.Iterator;

public class IteratorEx {
    public static void main(String[] args) {
        ArrayList <String> l = new ArrayList<>();
        l.add("Java");
        l.add("C++");
        l.add("Python");

        Iterator <String> i = l.iterator();
        while(i.hasNext()){
            System.out.println(i.next());
        }
    }
}
