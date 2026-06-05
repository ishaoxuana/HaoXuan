package Servlet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
@WebFilter("/*")
public class FilterServlet implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        String[] urls = new String[]{"/Login", "/Servlet.LoginServlet"};
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpSession session = request.getSession();
        String url = request.getRequestURL().toString();
        for (String s : urls){
            if (url.contains(s)){
                filterChain.doFilter(servletRequest, servletResponse);
                return;
            }
        }
        Object user = session.getAttribute("user");
        if (user == null){
            request.setAttribute("nologin", 1);
            request.getRequestDispatcher("login.jsp").forward(servletRequest, servletResponse);
        }else{
            filterChain.doFilter(servletRequest, servletResponse);
        }
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
