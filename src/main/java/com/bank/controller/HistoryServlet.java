package com.bank.controller;

import com.bank.model.Account;
import com.bank.model.User;
import com.bank.service.BankService;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/history")
public class HistoryServlet extends HttpServlet {
    private final BankService service = new BankService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            User user = (User) req.getSession().getAttribute("user");
            Account acc = service.getAccount(user.getUserId());
            req.setAttribute("account", acc);
            req.setAttribute("txns", service.getHistory(acc.getAccountId()));
            req.getRequestDispatcher("/WEB-INF/views/history.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}