package ui;

import java.util.Scanner;

import core.DomusControl;

public class CreateDevice 
{
    public void display(DomusControl domusControl, Scanner scan, String houseId , String roomID)
    {
        UtilitiesUI.clearConsole();
        System.out.println ("Lista de tipos de dispositivos:");

        UtilitiesUI.displayList(domusControl.getDevicesTypesList());

        System.out.println("Insira o tipo do novo dispositivo:");
        String deviceType = scan.nextLine();

        System.out.println("Insira o nome do novo dispositivo:");
        String deviceName = scan.nextLine();

        String deviceTypeString = UtilitiesUI.selectFromListIndex(domusControl.getDevicesTypesList(), deviceType);

        domusControl.createDeviceToRoom(houseId, roomID, deviceName, deviceTypeString);

    }
}