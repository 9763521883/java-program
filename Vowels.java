public class Vowels{
	public static void main(String args[]){
		String str = "Educatin";
		int count = 0;
		char vowels[] = {'A','a','E','e','I','i','O','o','U','u'};
		for(int i=0;i<str.length()-1;i++){
			for(int j=0;j<vowels.length;j++){
				if(vowels[j]==str.charAt(i)){
					count++;
				}
			}
			
		}
		System.out.print(count);
	}
}