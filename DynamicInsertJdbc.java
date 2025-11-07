import java.sql.*;
import java.io.*;
import java.util.*;

public class DynamicInsertJdbc{
	public static void main(String args[]){
		try{
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			String url = "jdbc:mysql://localhost:3306/user";
			String usname = "root";
			String pass = "root";
			
			Connection cn = DriverManager.getConnection(url,usname,pass);
			
			String q = "insert into demo (name,salary) values (?,?)";
			PreparedStatement pstmt = cn.prepareStatement(q);
			
			//BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			Scanner br = new Scanner(System.in);
			System.out.println("Enter name:");
			String name = br.readLine();
			
			System.out.println("Enter salary:");
			int sal = Integer.parseInt(br.readLine());
			
			
			pstmt.setString(1,name);
			pstmt.setInt(2,sal);
			
			pstmt.executeUpdate();
			System.out.println("Record inserted");
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}

			