package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectProducts {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Super";
        String user = "root";
        String password = "Ramya@1011";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Products")) {

            System.out.println("----- Product List -----");
            while (rs.next()) {
                int id = rs.getInt("product_id");
                String name = rs.getString("product_name");
                String category = rs.getString("category");
                double price = rs.getDouble("price");
                int stock = rs.getInt("stock_quantity");

                System.out.printf("ID: %d | Name: %s | Category: %s | Price: %.2f | Stock: %d%n",
                        id, name, category, price, stock);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
