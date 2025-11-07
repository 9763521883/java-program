public class Grade{
	public static void main(String args[]){
		char grade = 'A';
		switch(grade){
			case 'A':
				System.out.println("Very Good");
			break;
			case 'B':
				System.out.println("Good");
			break;
			case 'C':
				System.out.println("Average");
			break;
			default:
				System.out.print(grade);
		}
	}
}