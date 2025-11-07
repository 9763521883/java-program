import java.sql.*;
public class Conn{
    public static void main(String[] args) {
      try{
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/practice";
        String usname = "root";
        String pass = "root";

        Connection cn = DriverManager.getConnection(url,usname,pass);

        String query = "create table stud (stud_id int primary key, stud_name varchar(20), stud_age int)";
		
		Statement st = cn.createStatement();
		st.executeUpdate(query);
		
		String q1 = "insert into stud values(1,"Narasgonda",23);";
		st.executeUpdate(q1);
        

      }catch(Exception e){
        e.printStackTrace();
      }
    }
}