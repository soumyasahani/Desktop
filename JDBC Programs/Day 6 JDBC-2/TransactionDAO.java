import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionDAO {

    public void deposit(int accountId, BigDecimal amount) throws SQLException {
        validateAmount(amount);

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try {
                BigDecimal balance = getBalance(conn, accountId);
                updateBalance(conn, accountId, balance.add(amount));
                addTransaction(conn, accountId, "DEPOSIT", amount, null);
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public void withdraw(int accountId, BigDecimal amount) throws SQLException {
        validateAmount(amount);

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try {
                BigDecimal balance = getBalance(conn, accountId);

                if (balance.compareTo(amount) < 0) {
                    throw new SQLException("Insufficient balance.");
                }

                updateBalance(conn, accountId, balance.subtract(amount));
                addTransaction(conn, accountId, "WITHDRAW", amount, null);
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public void transfer(int fromId, int toId, BigDecimal amount)
            throws SQLException {

        validateAmount(amount);

        if (fromId == toId) {
            throw new SQLException("Source and destination accounts must differ.");
        }

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try {
                BigDecimal fromBalance = getBalance(conn, fromId);
                BigDecimal toBalance = getBalance(conn, toId);

                if (fromBalance.compareTo(amount) < 0) {
                    throw new SQLException("Insufficient balance.");
                }

                updateBalance(conn, fromId, fromBalance.subtract(amount));
                updateBalance(conn, toId, toBalance.add(amount));

                addTransaction(conn, fromId, "TRANSFER_OUT", amount, toId);
                addTransaction(conn, toId, "TRANSFER_IN", amount, fromId);

                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    private BigDecimal getBalance(Connection conn, int accountId)
            throws SQLException {

        String sql = "SELECT balance FROM accounts WHERE id = ? FOR UPDATE";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, accountId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal("balance");
                }
            }
        }

        throw new SQLException("Account not found: " + accountId);
    }

    private void updateBalance(Connection conn, int accountId, BigDecimal balance)
            throws SQLException {

        String sql = "UPDATE accounts SET balance = ? WHERE id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setBigDecimal(1, balance);
            pstmt.setInt(2, accountId);
            pstmt.executeUpdate();
        }
    }

    private void addTransaction(Connection conn, int accountId, String type,
                                BigDecimal amount, Integer relatedAccountId)
            throws SQLException {

        String sql = "INSERT INTO transactions "
                + "(account_id, transaction_type, amount, related_account_id) "
                + "VALUES (?, ?, ?, ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, accountId);
            pstmt.setString(2, type);
            pstmt.setBigDecimal(3, amount);

            if (relatedAccountId == null) {
                pstmt.setNull(4, java.sql.Types.INTEGER);
            } else {
                pstmt.setInt(4, relatedAccountId);
            }

            pstmt.executeUpdate();
        }
    }

    private void validateAmount(BigDecimal amount) throws SQLException {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new SQLException("Amount must be greater than zero.");
        }
    }
}