package ui;

import java.util.List;
import java.util.Scanner;

import core.DomusControl;

/**
 * Displays Tier 2 statistics for a specific house.
 */
public class StatisticsMenu {

    public void display(DomusControl domusControl, Scanner scanner, String houseId) {
        boolean running = true;
        while (running) {
            UtilitiesUI.clearConsole();
            System.out.println("===== ESTATÍSTICAS =====");
            System.out.println("Casa: " + domusControl.getHouseAddress(houseId));
            System.out.println();
            System.out.println("1 - Consumo atual da casa (Wh)");
            System.out.println("2 - Top 3 dispositivos mais activados");
            System.out.println("3 - Top 3 dispositivos com mais tempo ligado");
            System.out.println("4 - Top 3 divisões com mais dispositivos (todas as casas)");
            System.out.println("5 - Casa com maior consumo (todas as casas)");
            System.out.println("6 - Dispositivos ativos agora");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");

            String opt = scanner.nextLine().trim();

            switch (opt) {
                case "1" -> {
                    int consumption = domusControl.getCurrentHouseConsumption(houseId);
                    System.out.println("\nConsumo atual: " + consumption + " Wh");
                    pause(scanner);
                }
                case "2" -> {
                    System.out.println("\nTop 3 dispositivos mais activados:");
                    List<String> top = domusControl.getTopDevicesByActivations(houseId, 3);
                    printList(top);
                    pause(scanner);
                }
                case "3" -> {
                    System.out.println("\nTop 3 dispositivos com mais tempo ligado:");
                    List<String> top = domusControl.getTopDevicesByOnTime(houseId, 3);
                    printList(top);
                    pause(scanner);
                }
                case "4" -> {
                    System.out.println("\nTop 3 divisões com mais dispositivos:");
                    List<String> top = domusControl.getTopRoomsByDeviceCount(3);
                    printList(top);
                    pause(scanner);
                }
                case "5" -> {
                    String best = domusControl.getHouseWithHighestConsumption();
                    System.out.println("\nCasa com maior consumo: " + (best != null ? best : "N/A"));
                    pause(scanner);
                }
                case "6" -> {
                    int active = domusControl.getActiveDeviceCount(houseId);
                    System.out.println("\nDispositivos ativos agora: " + active);
                    pause(scanner);
                }
                case "0" -> running = false;
                default  -> {
                    System.out.println("Opção inválida.");
                    pause(scanner);
                }
            }
        }
    }

    private void printList(List<String> items) {
        if (items.isEmpty()) {
            System.out.println("  (sem dados)");
        } else {
            for (int i = 0; i < items.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + items.get(i));
            }
        }
    }

    private void pause(Scanner scanner) {
        System.out.println("\nPrima ENTER para continuar...");
        scanner.nextLine();
    }
}