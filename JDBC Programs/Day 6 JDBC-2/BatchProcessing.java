import java.sql.*;

public class BatchProcessing {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "Somya@123";

        String sql = "INSERT INTO students (name, email, age) VALUES (?, ?, ?)";

        try (Connection conn =
                 DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "Alice");
            pstmt.setString(2, "alice@mail.com");
            pstmt.setInt(3, 20);
            pstmt.addBatch();

            pstmt.setString(1, "Bob");
            pstmt.setString(2, "bob@mail.com");
            pstmt.setInt(3, 22);
            pstmt.addBatch();

            pstmt.setString(1, "Charlie");
            pstmt.setString(2, "charlie@mail.com");
            pstmt.setInt(3, 21);
            pstmt.addBatch();

            int[] results = pstmt.executeBatch();

            System.out.println("Inserted " + results.length + " records");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}