import java.sql.*;
import java.math.BigDecimal;

public class JDBCDataTypes {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "Somya@123";

        String sql = "INSERT INTO products (name, price, created_date) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "Laptop");
            pstmt.setBigDecimal(2, new BigDecimal("45999.50"));
            pstmt.setDate(3, java.sql.Date.valueOf("2026-11-25"));

            pstmt.executeUpdate();
            System.out.println("Product inserted successfully!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}