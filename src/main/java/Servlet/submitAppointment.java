package Servlet;


import Impl.User;
import Impl.reservations;
import Tools.JDBC;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/submitAppointment")
public class submitAppointment extends HttpServlet {

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = (User)request.getSession().getAttribute("user");
        int user_id = user.getId();
        int room_id = Integer.parseInt(request.getParameter("roomId"));
        String res_date = request.getParameter("resDate");
        String time_slot = request.getParameter("timeSlot");
        int res_status = 0;
        reservations rv = new reservations(user_id, room_id,res_date,res_status,time_slot);
        try {
            JDBC.addAppointment(rv);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        response.sendRedirect("myReservations");
    }
    
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}
