package ui;

import java.util.ArrayList;
import java.util.Scanner;
import core.DomusControl;


public class HouseMainMenu 
{
    public boolean display(DomusControl domusControl, Scanner scan, String houseID) 
    {
        ArrayList<String> RoomList = domusControl.listRoomsInHouse(houseID);
        
        UtilitiesUI.clearConsole();

        System.out.println("===== MENU DA CASA =====");

        System.out.println("Morada: " + domusControl.getHouseAddress(houseID));
        System.out.println("Administrador: " + domusControl.getHouseAdminId(houseID));

        if (domusControl.getHouseAdminId(houseID) == null || domusControl.getHouseAdminId(houseID).equals(domusControl.getCurrentUser())) 
        {
            System.out.println("a - Adicionar utilizador à casa");
            System.out.println("0 - Criar divisão");
        }

        UtilitiesUI.displayList (RoomList);

        System.out.println("quit - Voltar ao menu anterior");

        String option = scan.nextLine().trim();
    
        switch (option) 
        {
            
            case "exit":
            case "q":
            case "quit":
                return false;

            case "0":

                if (domusControl.getHouseAdminId(houseID) == null || !domusControl.getHouseAdminId(houseID).equals(domusControl.getCurrentUser())) 
                {
                    return true;
                }
                UtilitiesUI.clearConsole();
                CreateRoom createRoom = new CreateRoom();
                createRoom.display(domusControl, scan, houseID);
                UtilitiesUI.clearConsole();
                break;

            case "a":

                if (domusControl.getHouseAdminId(houseID) == null || !domusControl.getHouseAdminId(houseID).equals(domusControl.getCurrentUser())) 
                {
                    return true;
                }
                UtilitiesUI.clearConsole();
                AddUserToHouse addUserToHouse = new AddUserToHouse();
                addUserToHouse.display(domusControl, scan, houseID);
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
