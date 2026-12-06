import java.sql.*;

public class TransactionDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "Somya@123";

        try (Connection conn =
                 DriverManager.getConnection(url, user, password)) {

            conn.setAutoCommit(false);

            try (PreparedStatement debit = conn.prepareStatement(
                     "UPDATE accounts SET balance = balance - 1000 WHERE id = 1");
                 PreparedStatement credit = conn.prepareStatement(
                     "UPDATE accounts SET balance = balance + 1000 WHERE id = 2")) {

                debit.executeUpdate();
                credit.executeUpdate();

                conn.commit();
                System.out.println("Transaction committed.");

            } catch (SQLException e) {
                conn.rollback();
                System.out.println("Transaction rolled back.");
                System.out.println(e.getMessage());

            } finally {
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}