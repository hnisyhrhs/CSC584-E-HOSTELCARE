
package com.ehostelcare.servlet;

import com.ehostelcare.dao.StudentDAO;
import com.ehostelcare.dao.TechnicianDAO;
import com.ehostelcare.dao.AdminDAO;

import com.ehostelcare.model.Student;
import com.ehostelcare.model.Technician;
import com.ehostelcare.model.Admin;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String role = request.getParameter("role");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (role == null || email == null || password == null
                || role.trim().isEmpty()
                || email.trim().isEmpty()
                || password.isEmpty()) {

            response.sendRedirect("login.jsp?status=empty");
            return;
        }

        email = email.trim();

        HttpSession session = request.getSession();

        if ("student".equals(role)) {

            StudentDAO dao = new StudentDAO();
            Student student = dao.loginStudent(email, password);

            if (student != null) {

                session.setAttribute("role", "student");
                session.setAttribute("email", student.getStudEmail());
                session.setAttribute("studID", student.getStudID());
                session.setAttribute("studName", student.getStudName());

                response.sendRedirect("studentdb.html");
                return;
            }

        } else if ("technician".equals(role)) {

            TechnicianDAO dao = new TechnicianDAO();
            Technician technician = dao.loginTechnician(email, password);

            if (technician != null) {

                session.setAttribute("role", "technician");
                session.setAttribute("email", technician.getTechEmail());
                session.setAttribute("techID", technician.getTechID());
                session.setAttribute("techName", technician.getTechName());
                session.setAttribute("departID", technician.getDepartID());

                response.sendRedirect("technician.html");
                return;
            }

        } else if ("admin".equals(role)) {

            AdminDAO dao = new AdminDAO();
            Admin admin = dao.loginAdmin(email, password);

            if (admin != null) {

                session.setAttribute("role", "admin");
                session.setAttribute("email", admin.getAdminEmail());
                session.setAttribute("adminID", admin.getAdminID());
                session.setAttribute("adminName", admin.getAdminName());

                response.sendRedirect("AdminDbServlet");
                return;
            }
        }

        response.sendRedirect("login.jsp?status=invalid");
    }
}
