package ui;

import java.util.ArrayList;
import java.util.Scanner;
import core.DomusControl;
import devices.Device;
import place.Room;

public class HouseMainMenu 
{
    public boolean display(DomusControl domusControl, Scanner scan, String houseID) 
    {
        ArrayList<String> RoomList = domusControl.listRoomsInHouse(houseID);
        
        UtilitiesUI.clearConsole();

        System.out.println("===== MENU DA CASA =====");

        System.out.println("Morada: " + domusControl.getHouseAddress(houseID));
        System.out.println("Administrador: " + domusControl.getHouseAdminId(houseID));

        System.out.println("0 - Criar divisão");

        UtilitiesUI.displayList (RoomList);

        String option = scan.nextLine().trim();
    
        switch (option) 
        {
            
            case "exit":
            case "q":
            case "quit":
                return false;

            case "0":
                UtilitiesUI.clearConsole();
                CreateRoom createRoom = new CreateRoom();
                createRoom.display(domusControl, scan, houseID);
                UtilitiesUI.clearConsole();
                break;
    
            default:
                String selectedRoomName = UtilitiesUI.selectFromListIndex (RoomList, option);

                String selectedRoomID = domusControl.getRoomIDByName(houseID, selectedRoomName);

                RoomsMainMenu roomsMainMenu = new RoomsMainMenu();
                boolean inRoomMenu = true;
                while (inRoomMenu)
                {
                    inRoomMenu = roomsMainMenu.display(domusControl, scan, houseID, selectedRoomID);
                }

                break;
        }

        return true;
    } 
}
