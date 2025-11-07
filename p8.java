class student{
	int rno;
	int mrk;
	float avg;
	void setrno(int prno){
		rno = prno;
	}
	void setmrk(int pmrk){
		mrk = pmrk;
	}
	int getrno(){
		return rno;
	}
	int getmrk(){
		return mrk;
	}
	float getaverage(){
		avg = mrk/5;
		return avg;
	}
}
public class p8{
	public static void main(String args[]){
		student s = new student();
		s.setrno(91);
		s.setmrk(450);
		System.out.println("Roll number:"+s.getrno());
		System.out.println("Marks:"+s.getmrk());
		System.out.print("Average:"+s.getaverage());
	}
}