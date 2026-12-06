import java.math.BigDecimal;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class BankApp {

    private static final Scanner sc = new Scanner(System.in);
    private static final Object accountDAO = createAccountDAO();
    private static final Object transactionDAO = createTransactionDAO();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== BANK ACCOUNT MANAGEMENT =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer Funds");
            System.out.println("5. View Account Details");
            System.out.println("6. View All Accounts");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = readInt();

            try {
                switch (choice) {
                    case 1:
                        createAccount();
                        break;
                    case 2:
                        deposit();
                        break;
                    case 3:
                        withdraw();
                        break;
                    case 4:
                        transfer();
                        break;
                    case 5:
                        viewAccount();
                        break;
                    case 6:
                        viewAllAccounts();
                        break;
                    case 7:
                        System.out.println("Thank you for using the Bank System.");
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private static void createAccount() throws SQLException {
        System.out.print("Enter account holder name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter opening balance: ");
        BigDecimal balance = readAmount();

        if (name.isEmpty() || balance.compareTo(BigDecimal.ZERO) < 0) {
            System.out.println("Invalid name or balance.");
            return;
        }

        Account account;
        try {
            try {
                account = Account.class.getConstructor(int.class, String.class, BigDecimal.class)
                        .newInstance(0, name, balance);
            } catch (NoSuchMethodException noFullConstructor) {
                try {
                    account = Account.class.getConstructor(String.class, BigDecimal.class)
                            .newInstance(name, balance);
                } catch (NoSuchMethodException noNameBalanceConstructor) {
                    account = Account.class.getConstructor().newInstance();
                    try {
                        java.lang.reflect.Field balanceField = Account.class.getDeclaredField("balance");
                        balanceField.setAccessible(true);
                        balanceField.set(account, balance);
                    } catch (ReflectiveOperationException e) {
                        throw new SQLException("Unable to set Account balance.", e);
                    }
                }
            }
        } catch (ReflectiveOperationException e) {
            throw new SQLException("Unable to create Account instance.", e);
        }

        int id = (Integer) invokeAccountDAO("createAccount", new Class<?>[] { Account.class }, account);

        System.out.println("Account created. Account ID: " + id);
    }

    private static void deposit() throws SQLException {
        System.out.print("Enter account ID: ");
        int id = readInt();

        System.out.print("Enter deposit amount: ");
        BigDecimal amount = readAmount();

        invokeTransactionDAO("deposit", new Class<?>[] { int.class, BigDecimal.class }, id, amount);
        System.out.println("Deposit successful.");
    }

    private static void withdraw() throws SQLException {
        System.out.print("Enter account ID: ");
        int id = readInt();

        System.out.print("Enter withdrawal amount: ");
        BigDecimal amount = readAmount();

        invokeTransactionDAO("withdraw", new Class<?>[] { int.class, BigDecimal.class }, id, amount);
        System.out.println("Withdrawal successful.");
    }

    private static void transfer() throws SQLException {
        System.out.print("Enter source account ID: ");
        int fromId = readInt();

        System.out.print("Enter destination account ID: ");
        int toId = readInt();

        System.out.print("Enter transfer amount: ");
        BigDecimal amount = readAmount();

        invokeTransactionDAO("transfer", new Class<?>[] { int.class, int.class, BigDecimal.class }, fromId, toId, amount);
        System.out.println("Transfer successful.");
    }

    private static void viewAccount() throws SQLException {
        System.out.print("Enter account ID: ");
        int id = readInt();

        Account account = (Account) invokeAccountDAO("getAccount", new Class<?>[] { int.class }, id);

        if (account == null) {
            System.out.println("Account not found.");
        } else {
            printAccount(account);
        }
    }

    private static void viewAllAccounts() throws SQLException {
        @SuppressWarnings("unchecked")
        List<Account> accounts = (List<Account>) invokeAccountDAO("getAllAccounts", new Class<?>[0]);

        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        for (Account account : accounts) {
            printAccount(account);
        }
    }

    private static void printAccount(Account account) {
        System.out.println(
                "ID: " + account.getId()
                + " | Holder: " + account.getAccountHolder()
                + " | Balance: " + account.getBalance()
        );
    }

    private static int readInt() {
        while (true) {
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private static BigDecimal readAmount() {
        while (true) {
            try {
                return new BigDecimal(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid amount: ");
            }
        }
    }

    private static Object createAccountDAO() {
        try {
            return Class.forName("AccountDAO").getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Unable to load AccountDAO.", e);
        }
    }

    private static Object createTransactionDAO() {
        try {
            return Class.forName("TransactionDAO").getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Unable to load TransactionDAO.", e);
        }
    }

    private static void invokeTransactionDAO(String methodName, Class<?>[] parameterTypes, Object... args)
            throws SQLException {
        try {
            Method method = transactionDAO.getClass().getMethod(methodName, parameterTypes);
            method.invoke(transactionDAO, args);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause instanceof SQLException) {
                throw (SQLException) cause;
            }
            if (cause instanceof RuntimeException) {
                throw (RuntimeException) cause;
            }
            throw new SQLException("TransactionDAO operation failed.", cause);
        } catch (ReflectiveOperationException e) {
            throw new SQLException("Unable to invoke TransactionDAO operation: " + methodName, e);
        }
    }

    private static Object invokeAccountDAO(String methodName, Class<?>[] parameterTypes, Object... args)
            throws SQLException {
        try {
            Method method = accountDAO.getClass().getMethod(methodName, parameterTypes);
            return method.invoke(accountDAO, args);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause instanceof SQLException) {
                throw (SQLException) cause;
            }
            if (cause instanceof RuntimeException) {
                throw (RuntimeException) cause;
            }
            throw new SQLException("AccountDAO operation failed.", cause);
        } catch (ReflectiveOperationException e) {
            throw new SQLException("Unable to invoke AccountDAO operation: " + methodName, e);
        }
    }
}