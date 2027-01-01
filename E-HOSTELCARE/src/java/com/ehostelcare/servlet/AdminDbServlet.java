package com.ehostelcare.servlet;

import com.ehostelcare.dao.TicketDAO;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// CONTROLLER: kumpul data statistik dari DAO untuk dashboard.
@WebServlet("/AdminDbServlet")
public class AdminDbServlet extends HttpServlet {
    @Override
    // Check session dulu, lepas tu forward ke admindb.jsp.
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        if (!AdminTktServlet.isAdmin(req)) { res.sendRedirect("login.jsp"); return; }
        TicketDAO dao = new TicketDAO();
        try {
            req.setAttribute("status", dao.countByStatus());
            req.setAttribute("category", dao.countByCategory());
            req.setAttribute("block", dao.hoursByBlock());
            req.setAttribute("tech", dao.technicianPerformance());
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        req.getRequestDispatcher("/WEB-INF/admin/admindb.jsp").forward(req, res);
    }
}
