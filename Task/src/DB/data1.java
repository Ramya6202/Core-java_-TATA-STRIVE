package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class data1 {

    public static void main(String[] args) {
        String dbURL = "jdbc:mysql://localhost:3306/Sample1";
        String username = "root";
        String password = "Ramya@1011";

        try (
            Connection conn = DriverManager.getConnection(dbURL, username, password);
            Statement stmt = conn.createStatement();
        ) {
            // Optional: Load the driver explicitly
            Class.forName("com.mysql.cj.jdbc.Driver");

            String selectSQL = "SELECT user_id, username, fullname, email FROM users";
            ResultSet rs = stmt.executeQuery(selectSQL);

            while (rs.next()) {
                int id = rs.getInt("user_id");
                String uname = rs.getString("username");
                String fullname = rs.getString("fullname");
                String email = rs.getString("email");

                System.out.println("ID: " + id + ", Username: " + uname + ", Fullname: " + fullname + ", Email: " + email);
            }

            rs.close();

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("Database error.");
            e.printStackTrace();
        }
    }
}
