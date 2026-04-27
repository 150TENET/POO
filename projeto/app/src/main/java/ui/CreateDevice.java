package ui;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Scanner;

import core.DomusControl;
import devices.Device;

public class CreateDevice 
{
    public void display(DomusControl domusControl, Scanner scan, String houseId)
    {
        System.out.println ("Lista de tipos de dispositivos:");

        UtilitiesUI.displayList(Arrays.stream(Device.class.getPermittedSubclasses())
            .map(Class::getSimpleName)
            .collect(java.util.stream.Collectors.toCollection(ArrayList::new)));
        
        System.out.println("Enter the name of the new device:");
        String deviceName = scan.nextLine();

        System.out.println("Enter the type of the new device:");
        String deviceType = scan.nextLine();
    }
}