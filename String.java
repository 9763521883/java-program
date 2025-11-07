import java.util.*;
public class String{
	public static void main(String args[]){
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter a String:");
		String str = sc.nextLine();
		
		var vCount = 0;
		var cCount = 0;
		var dCount = 0;
		var sCount = 0;
		
		str = str.toLowerCase();
		for(int i=0;i<str.length;i++){
			char ch = str.charAt(i);
			
			if(ch>='a' && ch<='z'){
				if(ch=='a' || ch =='e' || ch == 'i' || ch=='o' || ch=='u'){
					vCount++;
				}else{
					cCount++;
				}
			}else if(ch>='0' && ch<='9'){
				dCount++;
			}else if(ch==' '){
				sCount++;
			}
		}
		System.out.println("Vowels :"+vCount);
		System.out.println("Consonant :"+cCount);
		System.out.println("Digit:"+dCount);
		System.out.println("Spaces :"+sCount);
		
		sc.close();
	}
}
