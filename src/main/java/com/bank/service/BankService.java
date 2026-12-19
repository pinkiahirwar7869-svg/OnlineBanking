package com.bank.service;

import com.bank.dao.*;
import com.bank.model.*;
import com.bank.util.DBConnection;
import com.bank.util.PasswordUtil;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Random;

public class BankService {

    private final UserDAO userDAO = new UserDAO();
    private final AccountDAO accountDAO = new AccountDAO();
    private final TransactionDAO txnDAO = new TransactionDAO();

    // ---------- Register ----------
    public void register(String name, String email, String password) throws Exception {
        if (name == null || name.isBlank() || email == null || email.isBlank()
                || password == null || password.length() < 6) {
            throw new IllegalArgumentException("Invalid input. Password must be at least 6 characters.");
        }
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            if (userDAO.findByEmail(conn, email.trim().toLowerCase()) != null) {
                throw new IllegalArgumentException("Email already registered.");
            }

            User u = new User();
            u.setFullName(name.trim());
            u.setEmail(email.trim().toLowerCase());
            u.setPasswordHash(PasswordUtil.hash(password));
            int userId = userDAO.createUser(conn, u);

            accountDAO.createAccount(conn, userId, generateAccountNumber(conn));
            conn.commit();
        } catch (Exception e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            close(conn);
        }
    }

    // ---------- Login ----------
    public User login(String email, String password) throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            User u = userDAO.findByEmail(conn, email.trim().toLowerCase());
            if (u != null && PasswordUtil.verify(password, u.getPasswordHash())) {
                return u;
            }
            return null;
        }
    }

    // ---------- Read ----------
    public Account getAccount(int userId) throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            return accountDAO.findByUserId(conn, userId);
        }
    }

    public List<Transaction> getHistory(long accountId) throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            return txnDAO.getByAccount(conn, accountId);
        }
    }

    // ---------- Deposit ----------
    public void deposit(long accountId, BigDecimal amount) throws Exception {
        checkAmount(amount);
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            Account acc = accountDAO.findForUpdate(conn, accountId);
            accountDAO.updateBalance(conn, accountId, acc.getBalance().add(amount));
            txnDAO.add(conn, accountId, "DEPOSIT", amount, null);

            conn.commit();
        } catch (Exception e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            close(conn);
        }
    }

    // ---------- Withdraw ----------
    public void withdraw(long accountId, BigDecimal amount) throws Exception {
        checkAmount(amount);
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            Account acc = accountDAO.findForUpdate(conn, accountId);
            if (acc.getBalance().compareTo(amount) < 0) {
                throw new IllegalArgumentException("Insufficient balance.");
            }
            accountDAO.updateBalance(conn, accountId, acc.getBalance().subtract(amount));
            txnDAO.add(conn, accountId, "WITHDRAW", amount, null);

            conn.commit();
        } catch (Exception e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            close(conn);
        }
    }

    // ---------- Transfer ----------
    public void transfer(long fromId, String toAccNo, BigDecimal amount) throws Exception {
        checkAmount(amount);
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            Account target = accountDAO.findByAccountNumber(conn, toAccNo.trim());
            if (target == null) throw new IllegalArgumentException("Destination account not found.");
            if (target.getAccountId() == fromId) throw new IllegalArgumentException("Cannot transfer to the same account.");

            // lock in consistent order to avoid deadlock
            long firstId = Math.min(fromId, target.getAccountId());
            long secondId = Math.max(fromId, target.getAccountId());
            Account first = accountDAO.findForUpdate(conn, firstId);
            Account second = accountDAO.findForUpdate(conn, secondId);
            Account from = (first.getAccountId() == fromId) ? first : second;
            Account to = (first.getAccountId() == fromId) ? second : first;

            if (from.getBalance().compareTo(amount) < 0) {
                throw new IllegalArgumentException("Insufficient balance.");
            }

            accountDAO.updateBalance(conn, from.getAccountId(), from.getBalance().subtract(amount));
            accountDAO.updateBalance(conn, to.getAccountId(), to.getBalance().add(amount));
           // if (true) throw new RuntimeException("rollback test");
            txnDAO.add(conn, from.getAccountId(), "TRANSFER_OUT", amount, to.getAccountNumber());
            txnDAO.add(conn, to.getAccountId(), "TRANSFER_IN", amount, from.getAccountNumber());

            conn.commit();
        } catch (Exception e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            close(conn);
        }
    }

    // ---------- Helpers ----------
    private void checkAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        if (amount.scale() > 2) {
            throw new IllegalArgumentException("Amount can have at most 2 decimal places.");
        }
    }

    private String generateAccountNumber(Connection conn) throws SQLException {
        Random r = new Random();
        String accNo;
        do {
            accNo = "10" + String.format("%010d", (long) (r.nextDouble() * 1_000_000_0000L));
        } while (accountDAO.findByAccountNumber(conn, accNo) != null);
        return accNo;
    }

    private void close(Connection conn) {
        if (conn != null) {
            try {
                conn.setAutoCommit(true);
                conn.close();
            } catch (SQLException ignored) {}
        }
    }
}