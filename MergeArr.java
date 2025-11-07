public class MergeArr{
	public static void main(String args[]){
		int[] a = {1,2,3};
		int[] b = {4,5,6};
		int[] merge = new int[a.length + b.length];
		
		for(int i=0;i<a.length;i++){
			merge[i] = a[i];
		}
		for(int j=0;j<b.length;j++){
			merge[a.length+j] = b[j];
	
		}
		for(int k=0;k<merge.length;k++){
			System.out.print(merge[k]);
		}
		
	}
}
