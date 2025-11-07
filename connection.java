import java.sql.*;
public class connection{
	public static void main(String args[]){
		try{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		String url = "jdbc:mysql://localhost:3306/user";
		String usname = "root";
		String pass = "root";
		
		Connection cn = DriverManager.getConnection(url,usname,pass);
		
		if(cn.isClosed()){
			System.out.println("Connection is closed...");
		}else{
			System.out.println("Connectino is established...");
		}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}