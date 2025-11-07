import java.sql.*;
import java.io.*;
public class UpdateJdbc{
	public static void main(String args[]){
		try{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		String url = "jdbc:mysql://localhost:3306/user";
		String usname = "root";
		String pass = "root";
		
		Connection cn = DriverManager.getConnection(url,usname,pass);
		
		String q = "update emp2 set name=?,salary=? where id = ?";
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter Name:");
		String name = br.readLine();
		
		System.out.println("Enter Salary:");
		int salary = Integer.parseInt(br.readLine());
		
		System.out.println("Enter Id:");
		int id = Integer.parseInt(br.readLine());
		
		PreparedStatement pstmt = cn.prepareStatement(q);
		
		pstmt.setString(1,name);
		pstmt.setInt(2,salary);
		pstmt.setInt(3,id);
		pstmt.executeUpdate();
		
		System.out.println("Done....");
		cn.close();
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}