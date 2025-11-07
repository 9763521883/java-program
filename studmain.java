class student{
	private int rno,mrk;
	private double avg;
	
	void setRno(int prno){
		rno = prno;
	}
	void setMrk(int pmrk){
		mrk = pmrk;
	}
	int getMrk(){
		return mrk;
	}
	int getRno(){
		return rno;
	}
	double getAvg(){
		avg = mrk/3;
		return avg;
	}
}
public class studmain{
	public static void main(String args[]){
		student s = new student();
		s.setRno(91);
		s.setMrk(400);
		System.out.println("Student Roll No ="+setRno());
		System.out.println("Student Mark ="+s.getMrk());
	}
}