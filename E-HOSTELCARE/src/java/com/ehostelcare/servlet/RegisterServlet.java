package com.ehostelcare.servlet;

import com.ehostelcare.dao.StudentDAO;
import com.ehostelcare.model.Student;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String studName = request.getParameter("studName");
        String studEmail = request.getParameter("studEmail");
        String studPassword = request.getParameter("studPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        // Check empty fields
        if (studName == null || studEmail == null
                || studPassword == null || confirmPassword == null
                || studName.trim().isEmpty()
                || studEmail.trim().isEmpty()
                || studPassword.isEmpty()
                || confirmPassword.isEmpty()) {

            response.sendRedirect("register.jsp?status=empty");
            return;
        }

        // Check minimum password length
        if (studPassword.length() < 8) {

            response.sendRedirect("register.jsp?status=weakpassword");
            return;
        }

        // Check password confirmation
        if (!studPassword.equals(confirmPassword)) {

            response.sendRedirect("register.jsp?status=mismatch");
            return;
        }

        StudentDAO studentDAO = new StudentDAO();

        // Check duplicate email
        if (studentDAO.isEmailExists(studEmail.trim())) {

            response.sendRedirect("register.jsp?status=exists");
            return;
        }

        // Create student object
        Student student = new Student();

        student.setStudName(studName.trim());
        student.setStudEmail(studEmail.trim());
        student.setStudPassword(studPassword);

        // Register student
        boolean success = studentDAO.registerStudent(student);

        if (success) {

            response.sendRedirect("register.jsp?status=success");

        } else {

            response.sendRedirect("register.jsp?status=failed");
        }
    }
}