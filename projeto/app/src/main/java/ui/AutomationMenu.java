package ui;

import java.util.List;
import java.util.Scanner;

import core.DomusControl;

/**
 * Tier 3 — Automation management UI.
 *
 * For the demo the "Create" flow is intentionally simplified:
 * the four demo automations are already loaded via DemoData.
 * This menu shows, triggers, and removes them.
 */
public class AutomationMenu {

    public void display(DomusControl domusControl, Scanner scanner, String houseId) {
        boolean running = true;
        while (running) {
            UtilitiesUI.clearConsole();
            System.out.println("===== AUTOMAÇÕES =====");
            System.out.println("Casa: " + domusControl.getHouseAddress(houseId));
            System.out.println();

            List<String> names = domusControl.listAutomationNamesForHouse(houseId);
            if (names.isEmpty()) {
                System.out.println("  (sem automações definidas)");
            } else {
                for (int i = 0; i < names.size(); i++) {
                    System.out.println("  " + (i + 1) + ". " + names.get(i));
                }
            }

            System.out.println();
            System.out.println("1 - Avaliar todas as automações agora");
            System.out.println("2 - Remover automação");
            System.out.println("0 - Voltar ao menu anterior");
            System.out.println("────────────────────────────");
            System.out.print("Escolha uma opção: ");

            String opt = scanner.nextLine().trim();

            switch (opt) 
            {
                case "q","quit","exit" -> running = false;
                case "1" -> {
                    List<String> fired = domusControl.evaluateAutomationsForHouse(houseId);
                    if (fired.isEmpty()) {
                        System.out.println("Nenhuma automação disparou (condições não satisfeitas).");
                    } else {
                        System.out.println("Automações que dispararam:");
                        fired.forEach(n -> System.out.println("  ✓ " + n));
                    }
                    pause(scanner);
                }
                case "2" -> {
                    if (names.isEmpty()) {
                        System.out.println("Sem automações para remover.");
                        pause(scanner);
                        break;
                    }
                    System.out.print("Número da automação a remover: ");
                    try {
                        int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
                        if (idx >= 0 && idx < names.size()) {
                            // Extract plain name (before " @ " if present)
                            String plainName = names.get(idx).split(" @ ")[0];
                            domusControl.removeAutomationFromHouse(houseId, plainName);
                            System.out.println("Automação removida.");
                        } else {
                            System.out.println("Índice inválido.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida.");
                    }
                    pause(scanner);
                }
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