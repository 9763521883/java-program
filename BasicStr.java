public class BasicStr {
	public static void main(String args[]){
		String str = "Hello 879";
		String res = "";
		
		for(int i=0;i<str.length()-1;i++){
			res += str.charAt(i);
		}
	int vCount = 0;
	int cCount = 0;
	int dCount = 0;
	int sCount = 0;
	String vowel[] = {'A','a','E','e','I','i','O','o','U','u'};
	int digit[] = {0,1,2,3,4,5,6,7,8,9};
	String space = " ";
	
	for(int i=0;i<str.length()-1;i++){
		if(str.equals(vowel.charAt(i)){
			vCount++;
		}
	}
	System.out.println(vCount);
	else{
		cCount++;
	}
	System.out.println(cCount);
	if(str.equals(digit.charAt(i)){
		dCount++;
	}
	System.out.println(dCount);
	if(str.equals(space)){
		sCount++;
	}
	System.out.println(sCount);
	}
}
