public class SecP{
	public static void main(String args[]){
		int[] a = {1,2,4,5};
		int first = a[0];
		int second = a[1];
		
		for(int i=0;i<a.length;i++){
			if(a[i]>first){
				
				second = first;
				first = a[i];
			}else if(a[i]>second && a[i]!=first){
				second = a[i];
			}
			}
			System.out.print("Second largest element :"+second);
		}
		
	}
