class emp{
	String name;
	int id;
	double salary;
	emp(String name,int id,double salary){
		this.name = name;
		this.id = id;
		this.salary = salary;
	}
	void empinfo(){
		System.out.println("Employee name:"+name);
		System.out.println("Employee id:"+id);
		System.out.println("Employee Salary:"+salary);
	}
}
public class employee{
	public static void main(String args[]){
		emp e1 = new emp("Narasgonda",1,25000);
		e1.empinfo();
		System.out.println();
		emp e2 = new emp("Akash",2,35000);
		e2.empinfo();
	}
}