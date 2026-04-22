package ui;

import java.util.Scanner;
import core.DomusControl;
import place.House;

public class HouseMainMenu 
{
    public boolean display(DomusControl domusControl, Scanner scan, String houseID) 
    {
        System.out.println("===== MENU DA CASA =====");

        House house = domusControl.getHouse(houseID);

        if (house == null) 
        {
            System.out.println("Casa não encontrada.");
            return false;
        }

        System.out.println("Morada: " + house.getAddress());
        System.out.println("Administrador: " + house.getAdminId());
        System.out.println("Número de divisões: " + house.getNumberOfRooms());

        System.out.println("0 - Criar divisão");

            String option = scan.nextLine().trim();
    
        switch (option) 
        {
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
