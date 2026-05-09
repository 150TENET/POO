package ui;

import java.util.Scanner;

import core.DomusControl;
import devices.BinaryDevices.AirConditioner;
import devices.Device;
import devices.PercentageDevice;
import devices.PercentageDevices.Lamp;

public class OperateDevice {

    public boolean display(DomusControl domusControl, Scanner scanner, String houseID, String roomID, String deviceID) {
        UtilitiesUI.clearConsole();

        Device device = domusControl.getDeviceFromRoom(houseID, roomID, deviceID);

        if (device == null) {
            System.out.println("Dispositivo não encontrado.");
            return false;
        }

        System.out.println("=== Menu de Operações do Dispositivo ===");
        System.out.println("Dispositivo: " + device.getName());
        System.out.println("Estado: " + (device.getState() ? "Ligado" : "Desligado"));
        System.out.println();
        System.out.println("1 - Ligar/Desligar Dispositivo");
        System.out.println("2 - Configurações do Dispositivo");
        System.out.println("3 - Ver Estado do Dispositivo");
        System.out.println("4 - Remover Dispositivo");
        System.out.println("0 - Voltar ao Menu Anterior");
        System.out.print("Escolha uma opção: ");

        String option = scanner.nextLine().trim().toLowerCase();

        switch (option) {
            case "0":
            case "q":
            case "quit":
            case "exit":
                return false;

            case "1":
                domusControl.toggleDevice(houseID, roomID, deviceID);
                System.out.println("Estado alterado com sucesso.");
                pause(scanner);
                break;

            case "2":
                configureDevice(domusControl, scanner, houseID, roomID, deviceID);
                break;

            case "3":
                showDeviceState(domusControl, scanner, houseID, roomID, deviceID);
                break;

            case "4":
                domusControl.removeDevice(houseID, roomID, deviceID);
                System.out.println("Dispositivo removido com sucesso.");
                pause(scanner);
                return false;

            default:
                System.out.println("Opção inválida.");
                pause(scanner);
                break;
        }

        return true;
    }

    private void configureDevice(DomusControl domusControl, Scanner scanner, String houseID, String roomID, String deviceID) {
        Device device = domusControl.getDeviceInternalFromRoom(houseID, roomID, deviceID);

        if (device == null) {
            System.out.println("Dispositivo não encontrado.");
            pause(scanner);
            return;
        }

        if (device instanceof PercentageDevice) {
            System.out.print("Novo nível (0-100): ");
            try {
                int level = Integer.parseInt(scanner.nextLine().trim());
                domusControl.setDeviceLevel(houseID, roomID, deviceID, level);
                System.out.println("Nível atualizado com sucesso.");
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        if (device instanceof Lamp lamp) {
            System.out.print("Nova temperatura Kelvin (2700-4000), ou ENTER para ignorar: ");
            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                try {
                    int kelvin = Integer.parseInt(input);
                    lamp.setTemperatureKelvin(kelvin);
                    System.out.println("Temperatura da lâmpada atualizada.");
                } catch (NumberFormatException e) {
                    System.out.println("Valor inválido.");
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
        }

        if (device instanceof AirConditioner ac) {
            System.out.print("Nova temperatura alvo (16-30), ou ENTER para ignorar: ");
            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                try {
                    int temperature = Integer.parseInt(input);
                    ac.setTargetTemperature(temperature);
                    System.out.println("Temperatura do ar condicionado atualizada.");
                } catch (NumberFormatException e) {
                    System.out.println("Valor inválido.");
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
        }

        pause(scanner);
    }

    private void showDeviceState(DomusControl domusControl, Scanner scanner, String houseID, String roomID, String deviceID) {
        Device device = domusControl.getDeviceFromRoom(houseID, roomID, deviceID);

        if (device == null) {
            System.out.println("Dispositivo não encontrado.");
            pause(scanner);
            return;
        }

        System.out.println("Nome: " + device.getName());
        System.out.println("Marca: " + device.getBrand());
        System.out.println("Modelo: " + device.getModel());
        System.out.println("Potência: " + device.getWattage());
        System.out.println("Estado: " + (device.getState() ? "Ligado" : "Desligado"));

        if (device instanceof PercentageDevice percentageDevice) {
            System.out.println("Nível: " + percentageDevice.getLevel() + "%");
        }

        if (device instanceof Lamp lamp) {
            System.out.println("Temperatura Kelvin: " + lamp.getTemperatureKelvin());
        }

        if (device instanceof AirConditioner ac) {
            System.out.println("Temperatura alvo: " + ac.getTargetTemperature());
        }

        pause(scanner);
    }

    private void pause(Scanner scanner) {
        System.out.println("Prima ENTER para continuar...");
        scanner.nextLine();
    }
}