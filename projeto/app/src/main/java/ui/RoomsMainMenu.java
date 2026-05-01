package ui;

import java.util.ArrayList;
import java.util.Scanner;

import core.DomusControl;

public class RoomsMainMenu 
{
    public boolean display (DomusControl domusControl, Scanner scanner, String houseID, String roomID)
    {
        UtilitiesUI.clearConsole();

        ArrayList<String> deviceList = domusControl.listDevicesInRoom(houseID, roomID);

        System.out.println("=== Menu Principal de Dispositivos ===");
        System.out.println("Selecione uma opção:");
        System.out.println("0 - Adicionar Dispositivo");

        UtilitiesUI.displayList(deviceList);

        String option = scanner.nextLine().trim().toLowerCase();

        switch (option) 
        {
            case "0":
                UtilitiesUI.clearConsole();
                CreateDevice createDevice = new CreateDevice();
                createDevice.display(domusControl, scanner, houseID, roomID);
                UtilitiesUI.clearConsole();
                break;

            case "exit":
            case "q":
            case "quit":
                return false;

            default:
                UtilitiesUI.selectFromListIndex(deviceList, option);

                boolean inDeviceMenu = true;

                while (inDeviceMenu)
                {
                    OperateDevice deviceMainMenu = new OperateDevice();
                    inDeviceMenu = deviceMainMenu.display(domusControl, scanner, houseID, roomID, option);
                }

                break;
        }
        return true;

    }    
}
