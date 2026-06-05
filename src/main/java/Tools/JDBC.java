package Tools;

import Impl.Room;
import Impl.User;
import Impl.reservations;
import org.testng.annotations.Test;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JDBC {

    public static int check(String username, String password) throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.jdbc.Driver");
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/exam", "root", "zhx10086");
        PreparedStatement ptmt = connection.prepareStatement("select * from user where username = ? and password = ?");
        ptmt.setString(1, username);
        ptmt.setString(2, password);
        ResultSet resultSet = ptmt.executeQuery();
        if (resultSet.next()){
           return resultSet.getInt("role");
        }else{
           return -1;

        }

    }
    
    public static User setUser(String username) throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.jdbc.Driver");
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/exam", "root", "zhx10086");
        PreparedStatement ptmt = connection.prepareStatement("select * from user where username = ?");
        ptmt.setString(1, username);
        ResultSet rs = ptmt.executeQuery();
        User user = new User();
        rs.next();
        user.setId(rs.getInt("id"));
        user.setUsername(rs.getString("username"));
        user.setName(rs.getString("name"));
        user.setPassword(rs.getString("password"));
        user.setRole(rs.getInt("role"));
        return user;

    }
    
    public static List<Room> getRoom() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.jdbc.Driver");
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/exam", "root", "zhx10086");
        Statement statement = connection.createStatement();
        String sql = "select * from room";
        List<Room> roomList = new ArrayList<>();
        ResultSet resultSet = statement.executeQuery(sql);
        while(resultSet.next()){
            Room room = new Room();
            room.setId(resultSet.getInt("id"));
            room.setRoom_name(resultSet.getString("room_name"));
            room.setCapacity(resultSet.getInt("capacity"));
            room.setHas_projector(resultSet.getInt("has_projector"));
            room.setStatus(resultSet.getInt("status"));
            roomList.add(room);
        }
        return roomList;
    }
    @Test
    public static void addAppointment(reservations rv) throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.jdbc.Driver");
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/exam", "root", "zhx10086");
        Statement statement = connection.createStatement();
        String sql = "insert into reservations (user_id, room_id, res_date, time_slot, res_status) values("+rv.getUser_id()+","+rv.getRoom_id()+",'"+rv.getRes_date()+"','"+rv.getTime_slot()+"',"+rv.getRes_status()+")";
        statement.executeUpdate(sql);
        
    }

    public static List<reservations> getReservations(int userId) throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.jdbc.Driver");
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/exam", "root", "zhx10086");
        Statement statement = connection.createStatement();
        List<reservations> reservationsList = new ArrayList<>();
        String sql = "select * from reservations join room on room.id = reservations.room_id where user_id = "+userId;
        ResultSet resultSet = statement.executeQuery(sql);
        while(resultSet.next()){
            reservations rv = new reservations();
            rv.setUser_id(resultSet.getInt("user_id"));
            rv.setRoom_id(resultSet.getInt("room_id"));
            rv.setRes_date(resultSet.getString("res_date"));
            rv.setTime_slot(resultSet.getString("time_slot"));
            rv.setRes_status(resultSet.getInt("res_status"));
            reservationsList.add(rv);

        }
            return reservationsList;
    }
    public static List<reservations> allApproval() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.jdbc.Driver");
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/exam", "root", "zhx10086");
        Statement statement = connection.createStatement();
        List<reservations> res = new ArrayList<>();
        String sql = "select * from reservations join room on room.id = reservations.room_id join user on user.id = reservations.user_id";
        ResultSet resultSet = statement.executeQuery(sql);
        while(resultSet.next()){
            reservations rv = new reservations();
            rv.setId(resultSet.getInt("id"));
            rv.setName(resultSet.getString("name"));
            rv.setRoom_name(resultSet.getString("room_name"));
            rv.setRes_date(resultSet.getString("res_date"));
            rv.setTime_slot(resultSet.getString("time_slot"));
            rv.setRes_status(resultSet.getInt("res_status"));
            res.add(rv);
        }
        return res;
    }
    public static void updateApproval(int id, int status) throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.jdbc.Driver");
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/exam", "root", "zhx10086");
        PreparedStatement ptmt = connection.prepareStatement("update reservations set res_status = ? where id = ?");
        ptmt.setInt(1, status);
        ptmt.setInt(2, id);
        ptmt.executeUpdate();

    }
}
