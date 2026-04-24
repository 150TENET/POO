package core;

import java.util.HashMap;
import java.util.Map;

import devices.*;
import place.House;
import place.Room;
import user.*;

public class Manager 
{


    // // UsersW

    // public void createUser(String email, String password) 
    // {
    //     User user = new User(email, password);
    //     this.usersMap.put(user.getEmail(), user);
    // }

    // public boolean hasUser(String email) 
    // {
    //     return this.usersMap.containsKey(email);
    // }

    // public User getUser(String email) 
    // {
    //     User u = this.usersMap.get(email);
    //     return (u == null) ? null : u.clone();
    // }

    // // Houses
    // public House createHouse(String address, String adminID) 
    // {
    //     String id = "h" + (housesMap.size() + 1);
    //     House house = new House(id, address, adminID);
    //     this.housesMap.put(id, house);
    //     associateHouseToUser(adminID, id);
    //     return house.clone();
    // }

    // public boolean hasHouse(String id) {
    //     return this.housesMap.containsKey(id);
    // }

    // public House getHouse(String id) 
    // {
    //     House h = this.housesMap.get(id);
    //     return (h == null) ? null : h.clone();
    // }

    // public void associateHouseToUser(String userEmail, String houseId) {
    //     User user = this.usersMap.get(userEmail);
    //     House house = this.housesMap.get(houseId);

    //     if (user != null && house != null) 
    //     {
    //         user.addHouse(house);
    //     }
    // }

    // // Rooms
    // public void addRoomToHouse(String houseId, String roomId, String roomName) {
    //     House house = this.housesMap.get(houseId);

    //     if (house != null) {
    //         house.addRoom(new Room(roomId, roomName));
    //     }
    // }

    // public Room getRoomFromHouse(String houseId, String roomId) {
    //     House house = this.housesMap.get(houseId);

    //     if (house == null) {
    //         return null;
    //     }

    //     return house.getRoom(roomId);
    // }


    // // Devices
    // public void addDeviceToRoom(String houseId, String roomId, Device device) {
    //     House house = this.housesMap.get(houseId);

    //     if (house != null && device != null) {
    //         house.addDeviceToRoom(roomId, device);
    //     }
    // }

    // public Device getDeviceFromRoom(String houseId, String roomId, String deviceId) {
    //     House house = this.housesMap.get(houseId);

    //     if (house == null) {
    //         return null;
    //     }

    //     return house.getDeviceFromRoom(roomId, deviceId);
    // }

    // public void turnOnDevice(String houseId, String roomId, String deviceId) {
    //     House house = this.housesMap.get(houseId);

    //     if (house != null) {
    //         house.turnOnDeviceInRoom(roomId, deviceId);
    //     }
    // }

    // public void turnOffDevice(String houseId, String roomId, String deviceId) {
    //     House house = this.housesMap.get(houseId);

    //     if (house != null) {
    //         house.turnOffDeviceInRoom(roomId, deviceId);
    //     }
    // }

    // public void toggleDevice(String houseId, String roomId, String deviceId) {
    //     House house = this.housesMap.get(houseId);

    //     if (house != null) {
    //         house.toggleDeviceInRoom(roomId, deviceId);
    //     }
    // }


}



