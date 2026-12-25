package com.ehostelcare.connection;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/TestDBServlet")
public class TestDBServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {

            Connection connection = DBConnection.getConnection();

            if (connection != null) {
                out.println("<h2>Database Connection Successful!</h2>");
                connection.close();
            } else {
                out.println("<h2>Database Connection Failed!</h2>");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}