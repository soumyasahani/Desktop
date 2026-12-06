import java.sql.*;

public class UpdatableResultSet {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "Somya@123";

        try (Connection conn =
                 DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement(
                 ResultSet.TYPE_SCROLL_INSENSITIVE,
                 ResultSet.CONCUR_UPDATABLE);
             ResultSet rs = stmt.executeQuery(
                 "SELECT id, name, marks FROM students")) {

            while (rs.next()) {
                if (rs.getInt("id") == 1) {
                    rs.updateDouble("marks", 95.5);
                    rs.updateRow();
                    System.out.println("Student marks updated.");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}