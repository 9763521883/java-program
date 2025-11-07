import java.util.*;
public class grading{
	public static void main(String args[]){
		int mrk;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Student Marks :");
		mrk = sc.nextInt();
		if(mrk>90){
			System.out.print("Excellent");
		}
		else if(mrk>80 && mrk<=90){
			System.out.print("Very good");
		}
		else if(mrk>70 && mrk<=80){
			System.out.print("Good");
		}
		else if(mrk>60 && mrk<=70){
			System.out.print("Average");
		}
		else if(mrk>=50 && mrk<=60){
			System.out.print("Pass");
		}
		else{
			System.out.print("Fail");
		}
	}
}
		