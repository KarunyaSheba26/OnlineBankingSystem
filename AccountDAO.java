package dao;

import util.DBConnection;
import java.sql.*;

public class AccountDAO {

    // Add Account
    public void addAccount(String name, double balance) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO account(name, balance) VALUES (?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setDouble(2, balance);

            ps.executeUpdate();
            System.out.println("Account Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Deposit Money
    public void deposit(int id, double amount) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE account SET balance = balance + ? WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Amount Deposited");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Withdraw Money
    public void withdraw(int id, double amount) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE account SET balance = balance - ? WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Amount Withdrawn");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Check Balance
    public void checkBalance(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT balance FROM account WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Balance: " + rs.getDouble("balance"));
            } else {
                System.out.println("Account not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Account
    public void deleteAccount(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM account WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Account Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}