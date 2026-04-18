package user;

import place.House;
import place.Room;
import devices.Device;

public class Administrator extends User {

    public Administrator(String email, String password) {
        super(email, password);
    }

    public Administrator(Administrator other) {
        super(other);
    }

    public House createHouse(String id, String address) {
        House house = new House(id, address);
        addHouse(house);
        return house;
    }

    public Room createRoom(House house, String id, String name) {
        Room room = new Room(id, name);
        house.addRoom(room);
        return room;
    }

    public void addDevice(Room room, Device device) {
        room.addDevice(device);
    }

    @Override
    public String getType() {
        return "Administrator";
    }

    @Override
    public Administrator clone() {
        return new Administrator(this);
    }
}