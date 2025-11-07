public class RemEleArr{
	public static void main(String args[]){
		int arr[] = {1,2,3,4,5};
		int pos = 3;
		int count = 0;
		for(int num:arr){
			if( num!=pos)
				count++;
		}
		
		int index = 0;
		int newarr[] = new int[count];
		for(int num:arr){
			if( num!=pos){
			newarr[index++] = num;
			}
			
		}
		
		for(int num:newarr){
			System.out.print(num);
		}
	}
}