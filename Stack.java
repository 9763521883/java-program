import java.util.*;
public class Stack{
	int arr[10];
	int top,n;
	void push(){
		if(top==10){
			System.out.println("Stack is full");
		}
	}
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int ch =0;
		System.out.println("Enter your choice:");
		ch = sc.nextInt();
		while(ch!=0){
			System.out.println("1.Push");
		}
		Stack s = new Stack();
		switch(ch){
			case 1:s.push();
			break;
		}
	}
}