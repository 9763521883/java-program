
import java.util.Scanner;
// class {

// }
class Data {

    Scanner in = new Scanner(System.in);

    void show() {

        System.out.println("Enter studen name :");
        String studName = in.next();
        System.out.println("Student Mobile Number :");
        long mobileNum = in.nextLong();
        System.out.println("Enter Email");
        String email = in.next();

    }

    void result() {
        
       String qualification="12th";
        if (qualification == "12th") {
            System.out.println("Enter 12 th marks % :");
            int hscMark = in.nextInt();
        } else if (qualification == "Diploma") {
            System.out.println("Enter Diploma marks :");
            int diplomaMark = in.nextInt();
        }
    }
}
class KIT extends data{
    
}

public class University {

    public static void main(String[] args) {
        Data d1 = new Data();
        d1.show();
        d1.result();

    }

}
