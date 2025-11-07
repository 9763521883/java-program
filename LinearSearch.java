public class LinearSearch {
	public static void main(String args[]) {
		
		int num[] = {1,2,3,4,5,6};
		int target = 9;
		
		for(int i=0;i<num.length;i++){
			if(target==num[i]){
				System.out.print(i);
			}else{
				System.out.print("Number is not in list!");
				break;
			}
		}
	}
} 