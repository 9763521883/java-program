public class ReverseNum {
    public static int reverseNum(int num,int r){
        int rev = 0;
        while(num!=0){
        
             rev = num%10 + num /10;
            
        }
        return rev;
    }
}
