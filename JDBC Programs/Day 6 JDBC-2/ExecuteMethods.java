import java.sql.*;

public class ExecuteMethods {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "Somya@123";

        try (Connection conn =
                 DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement()) {

            // 1. executeQuery() - for SELECT
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " " + rs.getString("name")
                );
            }

            // 2. executeUpdate() - for INSERT, UPDATE, DELETE
            int rows = stmt.executeUpdate(
                "UPDATE students SET age = age WHERE id = 1"
            );
            System.out.println(rows + " row(s) affected");

            // 3. execute() - for any SQL statement
            boolean isResultSet =
                stmt.execute("SELECT * FROM students");

            if (isResultSet) {
                ResultSet result = stmt.getResultSet();
                System.out.println("The statement returned a ResultSet.");
                while (result.next()) {
                    System.out.println(
                        result.getInt("id") + " " + result.getString("name")
                    );
                }
            } else {
                int count = stmt.getUpdateCount();
                System.out.println(count + " row(s) affected");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}