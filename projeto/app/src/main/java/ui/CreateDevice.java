package ui;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Scanner;

import core.DomusControl;
import devices.Device;

public class CreateDevice 
{
    public void display(DomusControl domusControl, Scanner scan, String houseId , String roomID)
    {
        System.out.println ("Lista de tipos de dispositivos:");

        ArrayList<String> deviceTypeArray = Arrays.stream(Device.class.getPermittedSubclasses())
            .map(Class::getSimpleName)
            .collect(java.util.stream.Collectors.toCollection(ArrayList::new));

        UtilitiesUI.displayList(deviceTypeArray);
        
        System.out.println("Insira o nome do novo dispositivo:");
        String deviceName = scan.nextLine();

        System.out.println("Insira o tipo do novo dispositivo:");
        String deviceType = scan.nextLine();

        String deviceTypeString = UtilitiesUI.selectFromListIndex(deviceTypeArray, deviceType);

        domusControl.createDeviceToRoom(houseId, roomID, deviceName, deviceTypeString);

    }
}