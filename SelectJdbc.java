import java.sql.*;

public class SelectJdbc {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/user";
        String user = "root";
        String password = "root";

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to DB
            Connection conn = DriverManager.getConnection(url, user, password);

            // Query
            String query = "SELECT * FROM emp2";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            // Table header
            System.out.printf("+----+----------------------+------------+%n");
            System.out.printf("| ID | Name                 | Salary     |%n");
            System.out.printf("+----+----------------------+------------+%n");

            // Table rows
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double salary = rs.getDouble("salary");

                System.out.printf("| %-2d | %-20s | %-10.2f |%n", id, name, salary);
            }

            // Table footer
            System.out.printf("+----+----------------------+------------+%n");

            // Close
            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
