package ui;

import java.util.Scanner;

import core.DomusControl;
import devices.Blinds;
import devices.Device;
import devices.Lamp;
import devices.Relay;
import devices.Speakers;

public class AddDevice 
{
    public void display(DomusControl domusControl, Scanner scan) 
    {
        System.out.print("ID da casa: ");
        String houseId = scan.nextLine();

        this.display(domusControl, scan, houseId);
    }

    public void display(DomusControl domusControl, Scanner scan, String houseId)
    {
        System.out.print("ID da divisão: ");
        String roomId = scan.nextLine();

        System.out.println("Tipo de dispositivo:");
        System.out.println("1 - Lamp");
        System.out.println("2 - Relay");
        System.out.println("3 - Speakers");
        System.out.println("4 - Blinds");
        System.out.print("Escolha uma opção: ");
        String type = scan.nextLine();

        System.out.print("ID do dispositivo: ");
        String deviceId = scan.nextLine();

        System.out.print("Marca: ");
        String brand = scan.nextLine();

        System.out.print("Modelo: ");
        String model = scan.nextLine();

        System.out.print("Consumo por hora (Wh): ");
        double wattage = Double.parseDouble(scan.nextLine());

        Device device = null;

        switch (type) {
            case "1":
                System.out.print("Luminosidade (0-100): ");
                int brightness = Integer.parseInt(scan.nextLine());

                System.out.print("Temperatura da cor (2700-4000): ");
                int temperature = Integer.parseInt(scan.nextLine());

                device = new Lamp(deviceId, brand, model, wattage, brightness, temperature);
                break;

            case "2":
                device = new Relay(deviceId, brand, model, wattage);
                break;

            case "3":
                System.out.print("Volume (0-100): ");
                int volume = Integer.parseInt(scan.nextLine());

                device = new Speakers(deviceId, brand, model, wattage, volume);
                break;

            case "4":
                System.out.print("Abertura (0-100): ");
                int opening = Integer.parseInt(scan.nextLine());

                device = new Blinds(deviceId, brand, model, wattage, opening);
                break;

            default:
                System.out.println("Tipo de dispositivo inválido.");
                return;
        }

        domusControl.addDeviceToRoom(houseId, roomId, device);

        System.out.println("Dispositivo adicionado com sucesso!");
    }
}