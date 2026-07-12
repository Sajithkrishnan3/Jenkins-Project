import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerDataAccess {

    // Check Balance
    public double getBalance(int customerId) {

        double balance = 0;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT balance FROM customers WHERE customer_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, customerId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                balance = rs.getDouble("balance");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return balance;
    }

    // Deposit
    public void deposit(int customerId, double amount) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE customers SET balance = balance + ? WHERE customer_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, amount);
            ps.setInt(2, customerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Deposit Successful!");
                addTransaction(customerId, "Deposit", amount);
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Withdraw
    public void withdraw(int customerId, double amount) {

    try {

        double balance = getBalance(customerId);

        if (amount > balance) {
            System.out.println("Insufficient Balance!");
            return;
        }

        Connection con = DBConnection.getConnection();

        String sql = "UPDATE customers SET balance = balance - ? WHERE customer_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, amount);
        ps.setInt(2, customerId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Withdrawal Successful!");
            addTransaction(customerId, "Withdraw", amount);
        }

        ps.close();
        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

public void viewTransactions(int customerId) {

    try {

        Connection con = DBConnection.getConnection();

        String sql = "SELECT transaction_type, amount, transaction_date " +
                     "FROM transactions WHERE customer_id = ? " +
                     "ORDER BY transaction_date DESC";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, customerId);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n===== TRANSACTION HISTORY =====");

        while (rs.next()) {

            System.out.println(
                rs.getString("transaction_type") +
                " | ₹" + rs.getDouble("amount") +
                " | " + rs.getTimestamp("transaction_date")
            );

        }

        rs.close();
        ps.close();
        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

public void addTransaction(int customerId, String type, double amount) {

    try {

        Connection con = DBConnection.getConnection();

        String sql =
            "INSERT INTO transactions(customer_id, transaction_type, amount) VALUES (?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, customerId);
        ps.setString(2, type);
        ps.setDouble(3, amount);

        ps.executeUpdate();

        ps.close();
        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

}