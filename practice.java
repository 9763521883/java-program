public class Practice{
	public static void main(String args[]){
		
		int[] arr = {1,2,3,4,5,6};
		int sum = 0;
		int eCount = 0;
		int oCount = 0;
		int pCount = 0;
		for(int i=0;i<arr.length;i++){
			if(arr[i]%2==0){
				eCount++;
			}else{
				oCount++;
			}
		}
		System.out.println(eCount);
		System.out.print(oCount);
	}
}