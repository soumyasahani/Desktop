import java.sql.*;

public class SavepointDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "Somya@123";

        try (Connection conn =
                 DriverManager.getConnection(url, user, password)) {

            conn.setAutoCommit(false);
            Savepoint sp1 = null;

            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate(
                    "UPDATE accounts SET balance = balance - 500 WHERE id = 1"
                );

                sp1 = conn.setSavepoint("AfterDebit");

                stmt.executeUpdate(
                    "UPDATE accounts SET balance = balance + 500 WHERE id = 2"
                );

                conn.commit();
                System.out.println("Transaction committed.");

            } catch (SQLException e) {
                if (sp1 != null) {
                    conn.rollback(sp1);
                } else {
                    conn.rollback();
                }

                System.out.println("Rolled back to savepoint.");
                System.out.println(e.getMessage());

            } finally {
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}