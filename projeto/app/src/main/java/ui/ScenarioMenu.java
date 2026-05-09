package ui;

import java.util.List;
import java.util.Scanner;

import core.DomusControl;

/**
 * Tier 3 — Scenario management UI.
 */
public class ScenarioMenu {

    public void display(DomusControl domusControl, Scanner scanner, String houseId) {
        boolean running = true;
        while (running) {
            UtilitiesUI.clearConsole();
            System.out.println("===== CENÁRIOS =====");
            System.out.println("Casa: " + domusControl.getHouseAddress(houseId));
            System.out.println();

            List<String> names = domusControl.listScenarioNamesForHouse(houseId);
            if (names.isEmpty()) {
                System.out.println("  (sem cenários definidos)");
            } else {
                for (int i = 0; i < names.size(); i++) {
                    System.out.println("  " + (i + 1) + ". " + names.get(i));
                }
            }

            System.out.println();
            System.out.println("1 - Activar cenário");
            System.out.println("2 - Remover cenário");
            System.out.println("quit - Voltar ao menu anterior");
            System.out.print("Escolha uma opção: ");

            String opt = scanner.nextLine().trim();

            switch (opt) 
            {
                case "q","quit","exit" -> running = false;
                case "1" -> 
                {
                    if (names.isEmpty()) {
                        System.out.println("Sem cenários disponíveis.");
                        break;
                    }
                    System.out.print("Número do cenário a activar: ");
                    try {
                        int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
                        if (idx >= 0 && idx < names.size()) {
                            String scenarioName = names.get(idx);
                            boolean ok = domusControl.executeScenario(houseId, scenarioName);
                            if (ok) {
                                System.out.println("✓ Cenário \"" + scenarioName + "\" executado com sucesso.");
                            } else {
                                System.out.println("Cenário não encontrado.");
                            }
                        } else {
                            System.out.println("Índice inválido.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida.");
                    }
                }

                case "2" -> 
                {
                    if (names.isEmpty()) {
                        System.out.println("Sem cenários para remover.");
                        break;
                    }
                    System.out.print("Número do cenário a remover: ");
                    try {
                        int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
                        if (idx >= 0 && idx < names.size()) {
                            domusControl.removeScenarioFromHouse(houseId, names.get(idx));
                            System.out.println("Cenário removido.");
                        } else {
                            System.out.println("Índice inválido.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida.");
                    }
                }
                default  -> {
                    System.out.println("Opção inválida.");
                }
            }
        }
    }
}