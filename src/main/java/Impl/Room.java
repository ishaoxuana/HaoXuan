package Impl;

public class Room {
    private int id;
    private String room_name;
    private int capacity;
    private int has_projector;
    private int status;

    public String getRoom_name() {
        return room_name;
    }

    public void setRoom_name(String room_name) {
        this.room_name = room_name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getHas_projector() {
        return has_projector;
    }

    public void setHas_projector(int has_projector) {
        this.has_projector = has_projector;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
