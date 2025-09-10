package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateProduct {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Super";
        String user = "root";
        String password = "Ramya@1011";

        int productId = 2;          // change this to the product_id you want to update
        double newPrice = 2.99;     // new price
        int newStock = 180;         // new stock quantity

        String updateSQL = "UPDATE Products SET price = ?, stock_quantity = ? WHERE product_id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(updateSQL)) {

            pstmt.setDouble(1, newPrice);
            pstmt.setInt(2, newStock);
            pstmt.setInt(3, productId);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Product updated successfully.");
            } else {
                System.out.println("No product found with ID " + productId);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
