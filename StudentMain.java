class Student{
	private String name;
	private int age;
	private String grade;
	
	public void setName(){
		System.out.println("Student name is:"+name);
	}
	public void setAge(){
		System.out.println("Student age is:"+age);
	}
	public void setGrade(){
		System.out.println("Student grade is:"+grade);
	}
	public String getName(){
		return name;
	}
	public int getAge(){
		return age;
	}
	public String getGrade(){
		return grade;
	}
}
public class StudentMain{
	public static void main(String args[]){
		Student s = new Student();
		s.setName("Narasgoda");
		s.setAge(23);
		s.setGrade("A+");
		
	}
}