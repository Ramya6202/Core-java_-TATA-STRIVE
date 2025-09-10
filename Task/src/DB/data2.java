package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class data2 {

    public static void main(String[] args) {
        String dbURL = "jdbc:mysql://localhost:3306/Sample1";
        String username = "root";
        String password = "Ramya@1011";

        // Try-with-resources for automatic closing
        try (
            Connection conn = DriverManager.getConnection(dbURL, username, password);
            PreparedStatement pstmt = conn.prepareStatement(
                "UPDATE users SET fullname = ?, email = ? WHERE username = ?");
        ) {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load driver

            // Set values to update
            pstmt.setString(1, "Keerthana ");                  // New fullname
            pstmt.setString(2, "v.kim@example.com");      // New email
            pstmt.setString(3, "Kim");                    // WHERE username = 'Kim'

            int rows = pstmt.executeUpdate();
            System.out.println(rows + " row(s) updated.");

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database error.");
            e.printStackTrace();
        }
    }
}
