package ui;

import java.util.List;
import java.util.Scanner;

import core.DomusControl;

/**
 * Tier 3 — Schedule management UI.
 */
public class ScheduleMenu {

    public void display(DomusControl domusControl, Scanner scanner, String houseId) {
        boolean running = true;
        while (running) {
            UtilitiesUI.clearConsole();
            System.out.println("===== ESCALONAMENTOS =====");
            System.out.println("Casa: " + domusControl.getHouseAddress(houseId));
            System.out.println("Hora simulada: " + domusControl.getSimulatedTime());
            System.out.println();

            List<String> names = domusControl.listScheduleNamesForHouse(houseId);
            if (names.isEmpty()) {
                System.out.println("  (sem escalonamentos definidos)");
            } else {
                for (int i = 0; i < names.size(); i++) {
                    System.out.println("  " + (i + 1) + ". " + names.get(i));
                }
            }

            System.out.println();
            System.out.println("1 - Avançar tempo e disparar escalonamentos");
            System.out.println("2 - Avaliar escalonamentos para hora atual");
            System.out.println("3 - Remover escalonamento");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");

            String opt = scanner.nextLine().trim();

            switch (opt) {
                case "1" -> {
                    System.out.print("Minutos a avançar: ");
                    try {
                        int minutes = Integer.parseInt(scanner.nextLine().trim());
                        domusControl.advanceTime(minutes);
                        System.out.println("Hora atual: " + domusControl.getSimulatedTime());
                    } catch (NumberFormatException e) {
                        System.out.println("Valor inválido.");
                    }
                    pause(scanner);
                }
                case "2" -> {
                    List<String> fired = domusControl.evaluateSchedulesForHouse(houseId);
                    if (fired.isEmpty()) {
                        System.out.println("Nenhum escalonamento disparou na hora atual.");
                    } else {
                        System.out.println("Escalonamentos que dispararam:");
                        fired.forEach(n -> System.out.println("  ✓ " + n));
                    }
                    pause(scanner);
                }
                case "3" -> {
                    if (names.isEmpty()) {
                        System.out.println("Sem escalonamentos para remover.");
                        pause(scanner);
                        break;
                    }
                    System.out.print("Número do escalonamento a remover: ");
                    try {
                        int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
                        if (idx >= 0 && idx < names.size()) {
                            String plainName = names.get(idx).split(" @ ")[0];
                            domusControl.removeScheduleFromHouse(houseId, plainName);
                            System.out.println("Escalonamento removido.");
                        } else {
                            System.out.println("Índice inválido.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida.");
                    }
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

    private void pause(Scanner scanner) {
        System.out.println("\nPrima ENTER para continuar...");
        scanner.nextLine();
    }
}