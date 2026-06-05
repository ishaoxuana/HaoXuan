package Impl;

public class reservations {
    private int id;
    private int user_id;
    private int room_id;
    private String res_date;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    private String time_slot;
    private int res_status;
    private String room_name;
    private String name;
    public reservations(int user_id, int room_id, String res_date, int res_status, String time_slot) {
        this.user_id = user_id;
        this.room_id = room_id;
        this.res_date = res_date;
        this.res_status = res_status;
        this.time_slot = time_slot;
    }

    public String getRoom_name() {
        return room_name;
    }

    public void setRoom_name(String room_name) {
        this.room_name = room_name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public reservations() {
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getRoom_id() {
        return room_id;
    }

    public void setRoom_id(int room_id) {
        this.room_id = room_id;
    }

    public String getTime_slot() {
        return time_slot;
    }

    public void setTime_slot(String time_slot) {
        this.time_slot = time_slot;
    }

    public String getRes_date() {
        return res_date;
    }

    public void setRes_date(String res_date) {
        this.res_date = res_date;
    }

    public int getRes_status() {
        return res_status;
    }

    public void setRes_status(int res_status) {
        this.res_status = res_status;
    }
}
