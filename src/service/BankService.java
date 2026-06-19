package service;

import model.BankAccount;
import java.sql.Connection;
import Database.DBConnection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;


public class BankService {


    public boolean addAccount(BankAccount account) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO accounts VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, account.getAccountNumber());
            ps.setString(2, account.getAccountHolderName());
            ps.setString(3, account.getAccountType());
            ps.setDouble(4, account.getBalance());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public void displayAllAccounts() {
        try {
            boolean found=false;
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM accounts";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                found=true;
                int accountNumber = rs.getInt("account_number");
                String name = rs.getString("account_holder_name");
                String type = rs.getString("account_type");
                double balance = rs.getDouble("balance");

                System.out.println("---------------------------");
                System.out.println("Account Number: " + accountNumber);
                System.out.println("Name: " + name);
                System.out.println("Account Type: " + type);
                System.out.println("Balance: " + balance);
                System.out.println("---------------------------");
            }
            if(!found){
                System.out.println("No Accounts found!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public BankAccount searchAccount(int accountnumber) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM accounts Where account_number=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, accountnumber);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int accountNumber = rs.getInt("account_number");
                String name = rs.getString("account_holder_name");
                String type = rs.getString("account_type");
                double balance = rs.getDouble("balance");
                BankAccount account = new BankAccount(
                        accountNumber,
                        name,
                        type,
                        balance
                );

                return account;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


    public boolean deposit(int accountNumber, double amount) {
        try {
            if (amount <= 0) {
                return false;
            }
            Connection con = DBConnection.getConnection();
            String sql = "Update accounts set balance=balance+? where account_number=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setInt(2, accountNumber);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean withdraw(int accountNumber, double amount) {
        if (amount <= 0) {
            return false;
        }
        BankAccount acc = searchAccount(accountNumber);
        if (acc == null) {
            return false;
        }
        if (acc.getBalance() < amount) {
            return false;
        }
        try {
            Connection con = DBConnection.getConnection();
            String sql = "Update accounts set balance=balance-? where account_number=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setInt(2, accountNumber);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }


    public boolean deleteAccount(int accountnumber) {
        BankAccount acc = searchAccount(accountnumber);
        if (acc == null) {
            return false;
        }
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE from accounts WHERE account_number=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, accountnumber);
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean transferMoney(int senderAccNum, int receiverAccNum, double amount) {
        if (amount <= 0) {
            return false;
        }
        if (senderAccNum == receiverAccNum) {
            return false;
        }
        BankAccount sender = searchAccount(senderAccNum);
        BankAccount receiver = searchAccount(receiverAccNum);
        if (sender == null || receiver == null || sender.getBalance() < amount) {
            return false;
        }
        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);
            String sql1 = "UPDATE accounts set balance=balance-? where account_number=?";
            PreparedStatement ps1 = con.prepareStatement(sql1);
            ps1.setDouble(1, amount);
            ps1.setInt(2, senderAccNum);
            int row1 = ps1.executeUpdate();

            String sql2 = "UPDATE accounts set balance=balance+? where account_number=?";
            PreparedStatement ps2 = con.prepareStatement(sql2);
            ps2.setDouble(1, amount);
            ps2.setInt(2, receiverAccNum);
            int row2 = ps2.executeUpdate();

            if (row1 == 1 && row2 == 1) {
                con.commit();
                con.setAutoCommit(true);
                return true;
            } else {
                con.rollback();
                return false;
            }

        } catch (SQLException e) {
            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    e.printStackTrace();
                }
            }
            e.printStackTrace();
            return false;
        }
    }
}