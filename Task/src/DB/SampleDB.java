package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SampleDB {
    public static void main(String[] args) {
        String dbURL = "jdbc:mysql://localhost:3306/Sample1";
        String username = "root";
        String password = "Ramya@1011";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");  // Load driver
            Connection conn = DriverManager.getConnection(dbURL, username, password);

            if (conn != null) {
                System.out.println("Connected to the database successfully!");
                conn.close();  // Close connection when done
            }
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Connection failed.");
            e.printStackTrace();
        }
    }
}
