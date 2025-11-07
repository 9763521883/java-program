public class DuplicateElementArr {
	public static int DuplicateArr(){
		int arr1[] = {1,2,3,1,2,3,4,4,5};
		int duplicate = 0;
		
		for(int i=0;i<arr1.length;i++) {
			for(int j=i+1;j<arr1.length;j++){
				if(arr1[i]==arr1[j]){
					duplicate = arr1[i];
				}
				
			}
			System.out.println(duplicate);
		}
		
		return duplicate;
	}
	public static void main(String args[]) {
		
		//System.out.println(duplicate);
		DuplicateArr();
	}
}