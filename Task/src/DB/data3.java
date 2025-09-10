package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class data3{

    public static void main(String[] args) {
        String dbURL = "jdbc:mysql://localhost:3306/Sample1";
        String username = "root";
        String password = "Ramya@1011";

        try (
            Connection conn = DriverManager.getConnection(dbURL, username, password);
            PreparedStatement pstmt = conn.prepareStatement(
                "DELETE FROM users WHERE username = ?");
        ) {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load driver

            // Set the username to delete
            pstmt.setString(1, "Kim"); // deletes the user with username = 'Kim'

            int rows = pstmt.executeUpdate();
            System.out.println(rows + " row(s) deleted.");

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database error.");
            e.printStackTrace();
        }
    }
}
