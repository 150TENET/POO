package ui;

import java.util.Scanner;

import core.DomusControl;

public class OperateDevice 
{
    public void turnOn(DomusControl domusControl, Scanner scan) 
    {
        System.out.print("ID da casa: ");
        String houseId = scan.nextLine();

        this.turnOn(domusControl, scan, houseId);
    }

    public void turnOn(DomusControl domusControl, Scanner scan, String houseId)
    {
        System.out.print("ID da divisão: ");
        String roomId = scan.nextLine();

        System.out.print("ID do dispositivo: ");
        String deviceId = scan.nextLine();

        //domusControl.turnOnDevice(houseId, roomId, deviceId);

        System.out.println("Dispositivo ligado com sucesso!");
    }

    public void turnOff(DomusControl domusControl, Scanner scan) 
    {
        System.out.print("ID da casa: ");
        String houseId = scan.nextLine();

        this.turnOff(domusControl, scan, houseId);
    }

    public void turnOff(DomusControl domusControl, Scanner scan, String houseId)
    {
        System.out.print("ID da divisão: ");
        String roomId = scan.nextLine();

        System.out.print("ID do dispositivo: ");
        String deviceId = scan.nextLine();

        //sdomusControl.turnOffDevice(houseId, roomId, deviceId);

        System.out.println("Dispositivo desligado com sucesso!");
    }
}
