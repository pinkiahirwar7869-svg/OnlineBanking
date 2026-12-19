package com.bank.controller;

import com.bank.model.Account;
import com.bank.model.User;
import com.bank.service.BankService;
import java.io.IOException;
import java.math.BigDecimal;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/transfer")
public class TransferServlet extends HttpServlet {
    private final BankService service = new BankService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        show(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            User user = (User) req.getSession().getAttribute("user");
            Account acc = service.getAccount(user.getUserId());
            service.transfer(acc.getAccountId(),
                    req.getParameter("toAccount"),
                    new BigDecimal(req.getParameter("amount").trim()));
            req.setAttribute("success", "Transfer successful.");
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Enter a valid amount.");
        } catch (IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Transfer failed. No money was deducted.");
        }
        show(req, resp);
    }

    private void show(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            User user = (User) req.getSession().getAttribute("user");
            req.setAttribute("account", service.getAccount(user.getUserId()));
        } catch (Exception e) {
            throw new ServletException(e);
        }
        req.getRequestDispatcher("/WEB-INF/views/transfer.jsp").forward(req, resp);
    }
}