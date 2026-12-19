package com.bank.dao;

import com.bank.model.Transaction;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    public void add(Connection conn, long accountId, String type,
                    BigDecimal amount, String related) throws SQLException {
        String sql = "INSERT INTO transactions (account_id, type, amount, related_account) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, accountId);
            ps.setString(2, type);
            ps.setBigDecimal(3, amount);
            ps.setString(4, related);
            ps.executeUpdate();
        }
    }

    public List<Transaction> getByAccount(Connection conn, long accountId) throws SQLException {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE account_id = ? ORDER BY txn_time DESC, txn_id DESC";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, accountId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Transaction t = new Transaction();
                    t.setTxnId(rs.getLong("txn_id"));
                    t.setAccountId(rs.getLong("account_id"));
                    t.setType(rs.getString("type"));
                    t.setAmount(rs.getBigDecimal("amount"));
                    t.setRelatedAccount(rs.getString("related_account"));
                    t.setTxnTime(rs.getTimestamp("txn_time"));
                    list.add(t);
                }
            }
        }
        return list;
    }
}
