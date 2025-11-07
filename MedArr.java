public class MedArr{
	public static void main(String args[]){
		int num1[] = {2,3,4};
		int num2[] = {5};
		int sum = 0;
		int med ;
		for(int i=0;i<num1.length;i++){
			for(int j=0;j<num2.length;j++){
			sum +=num1[i] + num2[j];
		}
		
			
		
		System.out.print(sum);
	}
	}
	
}
