import java.sql.*;
import java.util.Scanner;
public class Login{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter username :");
		String uname = sc.nextLine();
		
		System.out.print("Enter password:");
		String pass = sc.nextLine();
		
		try(Connection cn = DBConnection.getConnection()){
			String q = "Select * from users where username = ? and password = ?";
			
			PreparedStatement pst = cn.prepareStatement(q);
			pst.setString(1,uname);
			pst.setString(2,pass);
			
			ResultSet rs = pst.executeQuery();
			
			if(rs.next()){
				System.out.println("Login Successful!");
			}else{
				System.out.println("Invalid Credential!");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}