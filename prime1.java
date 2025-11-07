import java.util.*;

public class Prime1 {
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int t = sc.nextInt();
        int[] numbers = new int[t];

        System.out.println("Enter " + t + " numbers:");
        for (int i = 0; i < t; i++) {
            numbers[i] = sc.nextInt();
        }

        for (int num : numbers) {
            if (isPrime(num)) {
                System.out.println(num + " is a prime number");
            } else {
                System.out.println(num + " is a non-prime number");
            }
        }
    }
}
