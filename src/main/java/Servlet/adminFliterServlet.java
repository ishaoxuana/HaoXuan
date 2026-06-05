package Servlet;


import Impl.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
@WebFilter(urlPatterns = {"/admin_approval.jsp",  "/adminApprovalServlet"})
public class adminFliterServlet implements Filter {

    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if(user.getRole() != 1){
            request.setAttribute("noadmin", 1);
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }else {
                filterChain.doFilter(servletRequest, servletResponse);
        }
    }




}
