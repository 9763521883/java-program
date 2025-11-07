
public class Fibonacci {

    public static void main(String[] args) {
        int a = 0;
        int b = 1;
        System.err.println(a);
        System.out.println(b);
        for (int i = 1; i <= 9; i++) {
            int c = a + b;
            System.out.println(c);
            a = b;
            b = c;

        }
    }

}
