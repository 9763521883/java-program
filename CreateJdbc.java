import java.sql.*;

public class CreateJdbc{
	public static void main(String args[]){
		try{
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			String url = "jdbc:mysql://localhost:3306/user";
			String usname = "root";
			String pass = "root";
			
			Connection cn = DriverManager.getConnection(url,usname,pass);
			
			String q = "create table emp5(id int primary key auto_increment, name varchar(30), salary int)";
			
			Statement st = cn.createStatement();
			st.executeUpdate(q);
			
			System.out.println("Table Created Successfully...");
			
			cn.close();
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}