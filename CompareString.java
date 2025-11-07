import java.util.Scanner;
public class CompareString {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter First String :");
        String s1 = in.next();
        System.out.println("Enter Second String :");
        String s2 = in.next();

        if(s1.compareTo(s2)>0){
            System.out.println("First String is bigger ");
        }else if(s1.compareTo(s2)<0){
            System.out.println("Second String is bigger");
        }else{
            System.out.println("Both String are equals");
        }
    }

}
