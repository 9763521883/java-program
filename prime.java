
public class Prime {

    public static int primeNum(int num) {
        int count = 0;
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }
        if (count == 2) {
            System.out.println("Number is Prime");
        } else {
            System.out.println("Number is non Prime");
        }
        return count;
    }

    public static void main(String[] args) {
        int num1 = 11;
        for (int i = 0; i <= 100; i++) {
            primeNum(num1);
        }
    }
}
