public class P3{
	public static void main(String args[]){
		String strs[] = {"Akash","Vijay","Ajit"};
		
		for(int i=0;i<strs.length;i++){
			String s = strs[i];
			int length = strs[0];
			for(int j=0;j<length;j++){
				System.out.print(s[i]);
			}
			
		}
	}
}