import java.sql.*;

public class InsertJdbc{
	public static void main(String args[]){
		try{
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			String url = "jdbc:mysql://localhost:3306/user";
			String usname = "root";
			String pass = "root";
			
			Connection cn = DriverManager.getConnection(url,usname,pass);
			
			String q = "insert into emp2(name,salary) values(?,?)";
			
			PreparedStatement pstmt = cn.prepareStatement(q);
			
			
			pstmt.setString(1,"Narasgonda");
			
			
			pstmt.setInt(2,150000);
			
			pstmt.executeUpdate();
			System.out.println("Record is inserted successfully...");
			
			cn.close();
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}