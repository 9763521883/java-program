class student{
	String name;
	int rollNumber;
	double marks;
	student(String name,int rollNumber, double marks){
		this.name = name;
		this.rollNumber = rollNumber;
		this.marks = marks;
	}
	void studinfo(){
		System.out.println("Student Name :"+name);
		System.out.println("Student Roll No.:"+rollNumber);
		System.out.println("Student Marks:"+marks);
	}
}
public class studentinfo{
	public static void main(String args[]){
		student s1 = new student("Narasgonda",91,400);
		s1.studinfo();
	}
}