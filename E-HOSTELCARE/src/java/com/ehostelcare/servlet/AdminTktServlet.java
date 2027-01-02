package com.ehostelcare.servlet;

import com.ehostelcare.dao.TicketDAO;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// CONTROLLER: terima request, panggil DAO, hantar data ke JSP.
@WebServlet("/AdminTktServlet")
public class AdminTktServlet extends HttpServlet {

    // SESSION: hanya user yang login sebagai admin dibenarkan.
    static boolean isAdmin(HttpServletRequest req) {
        HttpSession s = req.getSession(false);
        return s != null && "admin".equals(s.getAttribute("role"));
    }

    // Kalau parameter tak wujud, pulangkan string kosong.
    private static String param(HttpServletRequest req, String name) {
        String v = req.getParameter(name);
        return v == null ? "" : v;
    }

    @Override
    // doGet: papar senarai tiket.
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        if (!isAdmin(req)) { res.sendRedirect("login.jsp"); return; }
        TicketDAO dao = new TicketDAO();
        try {
            req.setAttribute("tickets", dao.getTickets(param(req, "status"), param(req, "category"), param(req, "block")));
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        // forward: data dalam request dibawa ke View.
        req.getRequestDispatcher("/WEB-INF/admin/ticket.jsp").forward(req, res);
    }

    @Override
    // doPost: delete tiket duplicate.
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        if (!isAdmin(req)) { res.sendRedirect("login.jsp"); return; }
        TicketDAO dao = new TicketDAO();
        try {
            dao.delete(Integer.parseInt(param(req, "id")));
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        // redirect lepas POST, supaya refresh tak hantar form dua kali.
        res.sendRedirect("AdminTktServlet");
    }
}
