package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class data {

    public static void main(String[] args) {
        String dbURL = "jdbc:mysql://localhost:3306/Sample1";
        String username = "root";
        String password = "Ramya@1011";

                try (
            Connection conn = DriverManager.getConnection(dbURL, username, password);
            PreparedStatement pstmt = conn.prepareStatement(
                "INSERT INTO users (username, password, fullname, email) VALUES (?, ?, ?, ?)");
        ) {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load driver

            
            pstmt.setString(1, "Kim");
            pstmt.setString(2, "pass123");
            pstmt.setString(3, "Kim Taehyung");
            pstmt.setString(4, "kim@example.com");

            int rows = pstmt.executeUpdate();
            System.out.println(rows + " row(s) inserted.");

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database error.");
            e.printStackTrace();
        }
    }
}
