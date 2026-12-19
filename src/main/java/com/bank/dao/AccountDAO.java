package com.bank.dao;

import com.bank.model.Account;
import java.math.BigDecimal;
import java.sql.*;

public class AccountDAO {

    public void createAccount(Connection conn, int userId, String accNo) throws SQLException {
        String sql = "INSERT INTO accounts (user_id, account_number) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, accNo);
            ps.executeUpdate();
        }
    }

    public Account findByUserId(Connection conn, int userId) throws SQLException {
        return findOne(conn, "SELECT * FROM accounts WHERE user_id = ?", userId);
    }

    public Account findByAccountNumber(Connection conn, String accNo) throws SQLException {
        return findOne(conn, "SELECT * FROM accounts WHERE account_number = ?", accNo);
    }

    public Account findForUpdate(Connection conn, long accountId) throws SQLException {
        return findOne(conn, "SELECT * FROM accounts WHERE account_id = ? FOR UPDATE", accountId);
    }

    public void updateBalance(Connection conn, long accountId, BigDecimal newBalance) throws SQLException {
        String sql = "UPDATE accounts SET balance = ? WHERE account_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBigDecimal(1, newBalance);
            ps.setLong(2, accountId);
            ps.executeUpdate();
        }
    }

    private Account findOne(Connection conn, String sql, Object param) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, param);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Account a = new Account();
                    a.setAccountId(rs.getLong("account_id"));
                    a.setUserId(rs.getInt("user_id"));
                    a.setAccountNumber(rs.getString("account_number"));
                    a.setBalance(rs.getBigDecimal("balance"));
                    return a;
                }
            }
        }
        return null;
    }
}
