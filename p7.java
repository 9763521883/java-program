class person{
	int id;
	String name;
	void setId(int pid){
		id = pid;
	}
	void setName(String pname){
		name = pname;
	}
	int getId(){
		return id;
	}
	String getName(){
		return name;
	}
}
public class p7{
	public static void main(String args[]){
		person p = new person();
		p.setId(10);
		p.setName("Sachin");
		System.out.println("Person id:"+p.getId());
		System.out.println("Person name:"+p.getName());
	}
}
		