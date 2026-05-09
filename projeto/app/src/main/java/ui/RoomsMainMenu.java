package ui;

import java.util.ArrayList;
import java.util.Scanner;

import core.DomusControl;

public class RoomsMainMenu 
{
    public boolean display(DomusControl domusControl, Scanner scanner, String houseID, String roomID)
    {
        UtilitiesUI.clearConsole();

        ArrayList<String> deviceList = domusControl.listDevicesInRoom(houseID, roomID);

        System.out.println("=== MENU DOS DISPOSITIVOS ===");
        System.out.println("Selecione uma opção:");

        if (domusControl.getHouseAdminId(houseID) == null || domusControl.getHouseAdminId(houseID).equals(domusControl.getCurrentUser())) 
        {
            System.out.println("0 - Adicionar Dispositivo");
        } 
        UtilitiesUI.displayList(deviceList);

        System.out.println("quit - Voltar ao menu anterior");
        System.out.println("────────────────────────────");
        System.out.print("Escolha uma opção: ");

        String option = scanner.nextLine().trim().toLowerCase();

        switch (option) 
        {
            case "0":
                UtilitiesUI.clearConsole();

                if (domusControl.getHouseAdminId(houseID) == null || !domusControl.getHouseAdminId(houseID).equals(domusControl.getCurrentUser())) 
                {
                    break;
                }

                CreateDevice createDevice = new CreateDevice();
                createDevice.display(domusControl, scanner, houseID, roomID);

                break;

            case "exit":
            case "q":
            case "quit":
                return false;

            default:
                try 
                {
                    String selectedDeviceName = UtilitiesUI.selectFromListIndex(deviceList, option);

                    if (selectedDeviceName == null) 
                    {
                        System.out.println("Dispositivo inválido.");
                        pause(scanner);
                        break;
                    }

                    String selectedDeviceID = domusControl.getDeviceIdByName(houseID, roomID, selectedDeviceName);

                    if (selectedDeviceID == null) 
                    {
                        System.out.println("Dispositivo não encontrado.");
                        pause(scanner);
                        break;
                    }

                    boolean inDeviceMenu = true;

                    while (inDeviceMenu)
                    {
                        OperateDevice deviceMainMenu = new OperateDevice();
                        inDeviceMenu = deviceMainMenu.display(domusControl, scanner, houseID, roomID, selectedDeviceID);
                    }
                }
                catch (NumberFormatException e)
                {
                    System.out.println("Opção inválida.");
                    pause(scanner);
                }

                break;
        }

        return true;
    }

    private void pause(Scanner scanner) 
    {
        System.out.println("Prima ENTER para continuar...");
        scanner.nextLine();
    }
}