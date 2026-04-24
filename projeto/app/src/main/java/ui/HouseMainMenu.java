package ui;

import java.util.Scanner;
import core.DomusControl;

public class HouseMainMenu 
{
    public boolean display(DomusControl domusControl, Scanner scan, String houseID) 
    {
        System.out.println("===== MENU DA CASA =====");

        System.out.println("Morada: " + domusControl.getHouseAddress(houseID));
        System.out.println("Administrador: " + domusControl.getHouseAdminId(houseID));
        System.out.println("Número de divisões: " + domusControl.getHouseNumberOfRooms(houseID));

        System.out.println("0 - Criar divisão");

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
                System.out.println("Opção inválida.");
        }

        return true;
    } 
}
