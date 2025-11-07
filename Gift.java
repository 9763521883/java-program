import java.util.Scanner;
public class Gift {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter your time :");
       int time = sc.nextInt();
       if(time<5 && time !=0){
        System.out.println("Congratuation you got gift.");
       } else{
        System.out.println("Sorry you not come in required time");
       }
    }
}
