package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JoinExample {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/Super";
        String user = "root";
        String password = "Ramya@1011";

        String joinQuery = """
            SELECT 
                s.sale_id, 
                s.sale_date, 
                s.customer_name,
                si.quantity, 
                si.price, 
                p.product_name, 
                p.category
            FROM Sales1 s
            INNER JOIN SaleItems si ON s.sale_id = si.sale_id
            INNER JOIN Products p ON si.product_id = p.product_id;
        """;

        try (
            Connection conn = DriverManager.getConnection(url, user, password);
            PreparedStatement pstmt = conn.prepareStatement(joinQuery);
            ResultSet rs = pstmt.executeQuery()
        ) {

            while (rs.next()) {
                int saleId = rs.getInt("sale_id");
                String date = rs.getString("sale_date");
                String customer = rs.getString("customer_name");
                int quantity = rs.getInt("quantity");
                double price = rs.getDouble("price");
                String product = rs.getString("product_name");
                String category = rs.getString("category");

                System.out.printf("Sale ID: %d | Date: %s | Customer: %s | Product: %s | Category: %s | Quantity: %d | Price: %.2f%n",
                        saleId, date, customer, product, category, quantity, price);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
