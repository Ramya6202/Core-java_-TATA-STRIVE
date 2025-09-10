package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class market {

    public static void main(String[] args) {
        // Database connection details — replace with your actual credentials
        String url = "jdbc:mysql://localhost:3306/Super";  
        String user = "root";  
        String password = "Ramya@1011";  

        // Updated INSERT statement without supplier_id
        String insertSQL = "INSERT INTO Products (product_name, category, price, stock_quantity) VALUES (?, ?, ?, ?)";

        // Sample products data: product_name, category, price, stock_quantity
        Object[][] products = {
            {"Butter", "Dairy", 2.0, 100},
            {"Bread", "Bakery", 1.49, 150},
            {"Guva", "Fruits", 1.05, 200},
            {"Apple Juice", "Beverages", 3.50, 80},
            {"Bingo chips", "Snacks", 1.05, 120},
            {"Orage", "Fruits", 1.2, 180},
            {"Oats", "Breakfast", 3.0, 130},
            {"Tea (500g)", "Beverages", 6.0, 50}
        };

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {

            for (Object[] product : products) {
                pstmt.setString(1, (String) product[0]);   // product_name
                pstmt.setString(2, (String) product[1]);   // category

                Number price = (Number) product[2];
                pstmt.setDouble(3, price.doubleValue());   // price

                Number stockQty = (Number) product[3];
                pstmt.setInt(4, stockQty.intValue());      // stock_quantity

                pstmt.executeUpdate();
            }

            System.out.println("Products inserted successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
