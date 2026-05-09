package ui;

import java.util.ArrayList;
import java.util.Scanner;

import core.DomusControl;

/**
 * Main menu for a selected house.
 * Covers Tier 1-3: rooms, statistics, automations, schedules, scenarios.
 */
public class HouseMainMenu {

    public boolean display(DomusControl domusControl, Scanner scan, String houseID) {
        ArrayList<String> roomList = domusControl.listRoomsInHouse(houseID);

        UtilitiesUI.clearConsole();
        System.out.println("===== MENU DA CASA =====");
        System.out.println("Morada: "        + domusControl.getHouseAddress(houseID));
        System.out.println("Administrador: " + domusControl.getHouseAdminId(houseID));
        System.out.println("Hora simulada: " + domusControl.getSimulatedTime());
        System.out.println();
        System.out.println("── Divisões ──");
      
        if (domusControl.getHouseAdminId(houseID) == null || domusControl.getHouseAdminId(houseID).equals(domusControl.getCurrentUser())) 
        {
            System.out.println("0 - Criar divisão");
        }      
      
        UtilitiesUI.displayList(roomList);
        System.out.println();
        System.out.println("── Funcionalidades ──");
      
      
        if (domusControl.getHouseAdminId(houseID) == null || domusControl.getHouseAdminId(houseID).equals(domusControl.getCurrentUser())) 
        {
            System.out.println("u - Adicionar utilizador à casa");
        }
                               
        System.out.println("s - Estatísticas");
        System.out.println("a - Automações");
        System.out.println("e - Escalonamentos");
        System.out.println("c - Cenários");
        System.out.println("t - Avançar tempo");
        System.out.println("q - Voltar ao menu anterior");
        System.out.print("Escolha uma opção: ");

        if (domusControl.getHouseAdminId(houseID) == null || domusControl.getHouseAdminId(houseID).equals(domusControl.getCurrentUser())) 
        {
            System.out.println("a - Adicionar utilizador à casa");
            System.out.println("0 - Criar divisão");
        }

        String option = scan.nextLine().trim().toLowerCase();

        System.out.println("quit - Voltar ao menu anterior");

    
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

            case "u":

                if (domusControl.getHouseAdminId(houseID) == null || !domusControl.getHouseAdminId(houseID).equals(domusControl.getCurrentUser())) 
                {
                    return true;
                }
                UtilitiesUI.clearConsole();
                AddUserToHouse addUserToHouse = new AddUserToHouse();
                addUserToHouse.display(domusControl, scan, houseID);
                UtilitiesUI.clearConsole();
                break;

            case "s":
                new StatisticsMenu().display(domusControl, scan, houseID);
                break;

             case "a":
                new AutomationMenu().display(domusControl, scan, houseID);
                break;

             case "e":
                new ScheduleMenu().display(domusControl, scan, houseID);
                break;

             case "c":
                new ScenarioMenu().display(domusControl, scan, houseID);
                break;

             case "t":
                System.out.print("Minutos a avançar: ");
                try {
                    int min = Integer.parseInt(scan.nextLine().trim());
                    domusControl.advanceTime(min);
                } catch (NumberFormatException ex) {
                    System.out.println("Valor inválido.");
                }
                System.out.println("Prima ENTER para continuar...");
                scan.nextLine();
                break;
    
            default:

            
                // Treat as room index
                String selectedRoomName = UtilitiesUI.selectFromListIndex(roomList, option);
                if (selectedRoomName == null) break;

                String selectedRoomID = domusControl.getRoomIDByName(houseID, selectedRoomName);
                RoomsMainMenu roomsMenu = new RoomsMainMenu();
                boolean inRoomMenu = true;
                while (inRoomMenu) {
                    inRoomMenu = roomsMenu.display(domusControl, scan, houseID, selectedRoomID);
                }
            
        }

        return true;
    }
}