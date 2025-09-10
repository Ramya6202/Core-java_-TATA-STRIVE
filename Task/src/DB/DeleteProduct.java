package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteProduct {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Super";
        String user = "root";
        String password = "Ramya@1011";

        int productId = 5; // change this to the product_id you want to delete

        String deleteSaleItemsSQL = "DELETE FROM SaleItems WHERE product_id = ?";
        String deleteProductSQL = "DELETE FROM Products WHERE product_id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            // Disable auto-commit for transaction
            conn.setAutoCommit(false);

            try (PreparedStatement deleteSaleItemsStmt = conn.prepareStatement(deleteSaleItemsSQL);
                 PreparedStatement deleteProductStmt = conn.prepareStatement(deleteProductSQL)) {

                // Delete related rows in SaleItems
                deleteSaleItemsStmt.setInt(1, productId);
                int saleItemsDeleted = deleteSaleItemsStmt.executeUpdate();
                System.out.println("Deleted " + saleItemsDeleted + " related sale items.");

                // Delete product from Products
                deleteProductStmt.setInt(1, productId);
                int productsDeleted = deleteProductStmt.executeUpdate();

                if (productsDeleted > 0) {
                    System.out.println("Product deleted successfully.");
                } else {
                    System.out.println("No product found with ID " + productId);
                }

                // Commit transaction
                conn.commit();

            } catch (SQLException e) {
                // Rollback on error
                System.out.println("Error occurred, rolling back transaction.");
                conn.rollback();
                e.printStackTrace();
            } finally {
                // Re-enable auto-commit before closing connection
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
