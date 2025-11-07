public class DigitSum{
    public static void main(String args[]){
        int num = 5_2-3;
        System.out.println(num);
        int remainder = 0;
        int sum = 0;
        
        while(num !=0){
            remainder = num % 10;
            num /=10;
            sum +=remainder;
        }
        System.out.println("Sum is :"+sum);
    }
}