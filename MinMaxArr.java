public class MinMaxArr {
	public static void main(String args[]){
		int arr[] = {1,2,3,8,5,0,7};
		
		int Max = arr[0];
		int Min = arr[0];
		
		for(int i=0;i<arr.length;i++){
			if(arr[i] > Max){
				Max = arr[i];
			} else if(arr[i] < Min){
				Min = arr[i];
			}
		}
		System.out.println("Maximum array element is:"+Max);
		System.out.print("Minimum array element is:"+Min);
	}
}