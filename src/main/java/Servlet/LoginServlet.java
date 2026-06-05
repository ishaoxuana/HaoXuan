package Servlet;

import Impl.User;
import Tools.JDBC;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/Login")
public class LoginServlet extends HttpServlet {

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        if (username != null && password != null) {
            try {
                int role = JDBC.check(username, password);
                if (role != -1) {
                    User user = JDBC.setUser(username);
                    request.getSession().setAttribute("user", user);
                    if (role == 0) {
                        response.sendRedirect("Room");
                    } else {
                        response.sendRedirect("adminApprovalServlet");
                    }

                } else {
                    request.setAttribute("error", 1);
                    request.getRequestDispatcher("login.jsp").forward(request, response);

                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }else{
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }



}
