public class MissArr {
	public static void main(String args[]){
		
		int arr1[] = {2,4,6,10};
		for(int i=0;i<arr1.length;i++){
			arr1[i] = arr1[i]%2;
			System.out.println(arr1[i]);
		}
	}
}