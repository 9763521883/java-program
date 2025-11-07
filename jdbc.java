import java.sql.*;

public class jdbc{
	public static void main(String args[]){
		try{
		//register the jdbc driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		//creating the connection
		String url = "jdbc:mysql://localhost:3306/user";
		String usname = "root";
		String pass = "root";
		
		Connection cn = DriverManager.getConnection(url,usname,pass);
		
		if(cn.isClosed()){
			System.out.println("Connection is closed...");
		}else{
			System.out.println("Connection is established...");
		}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}