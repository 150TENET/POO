package ui;

import java.util.List;
import java.util.Scanner;

import core.DomusControl;
import core.Scenario;
import core.ScenarioCatalog;
import core.ScenarioCatalog.ScenarioTemplate;

/**
 * Tier 3 — Scenario management UI with catalog-based creation.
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
            System.out.println("1 - Criar novo cenário (a partir de catálogo)");
            System.out.println("2 - Activar cenário");
            System.out.println("3 - Remover cenário");
            System.out.println("quit - Voltar ao menu anterior");
            System.out.print("Escolha uma opção: ");

            String opt = scanner.nextLine().trim();

            switch (opt) 
            {
                case "q","quit","exit" -> running = false;
                
                case "1" -> criarCenario(domusControl, scanner, houseId);
                
                case "2" -> activarCenario(domusControl, scanner, houseId, names);
                
                case "3" -> removerCenario(domusControl, scanner, houseId, names);
                
                default  -> System.out.println("Opção inválida.");
            }
        }
    }

    /**
     * Create a new scenario from catalog template.
     */
    private void criarCenario(DomusControl domusControl, Scanner scanner, String houseId) {
        UtilitiesUI.clearConsole();
        System.out.println("===== CRIAR NOVO CENÁRIO =====");
        System.out.println();

        List<ScenarioTemplate> templates = ScenarioCatalog.getCatalog();
        System.out.println("Catálogo de cenários disponíveis:");
        for (int i = 0; i < templates.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + templates.get(i).name);
            System.out.println("     " + templates.get(i).description);
        }

        System.out.println();
        System.out.print("Número do cenário a criar (0 para cancelar): ");
        
        try {
            int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
            
            if (idx < 0) {
                System.out.println("Operação cancelada.");
                return;
            }
            
            if (idx >= 0 && idx < templates.size()) {
                ScenarioTemplate template = templates.get(idx);
                
                // Show details and ask for confirmation
                UtilitiesUI.clearConsole();
                System.out.println("===== CONFIRMAR CRIAÇÃO =====");
                System.out.println();
                System.out.println("Nome: " + template.name);
                System.out.println("Descrição: " + template.description);
                System.out.println("Ações: " + template.actionDescription);
                System.out.println();
                System.out.print("Confirmar criação? (s/n): ");
                
                String confirm = scanner.nextLine().trim().toLowerCase();
                if (confirm.equals("s") || confirm.equals("sim")) {
                    Scenario scenario = ScenarioCatalog.createScenarioFromTemplate(template);
                    domusControl.addScenarioToHouse(houseId, scenario);
                    System.out.println("✓ Cenário \"" + template.name + "\" criado com sucesso!");
                } else {
                    System.out.println("Operação cancelada.");
                }
            } else {
                System.out.println("Índice inválido.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
        }
        
        System.out.print("\nPressione Enter para continuar...");
        scanner.nextLine();
    }

    /**
     * Execute an existing scenario.
     */
    private void activarCenario(DomusControl domusControl, Scanner scanner, String houseId, List<String> names) {
        if (names.isEmpty()) {
            System.out.println("Sem cenários disponíveis.");
            System.out.print("Pressione Enter para continuar...");
            scanner.nextLine();
            return;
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
        
        System.out.print("Pressione Enter para continuar...");
        scanner.nextLine();
    }

    /**
     * Remove a scenario from the house.
     */
    private void removerCenario(DomusControl domusControl, Scanner scanner, String houseId, List<String> names) {
        if (names.isEmpty()) {
            System.out.println("Sem cenários para remover.");
            System.out.print("Pressione Enter para continuar...");
            scanner.nextLine();
            return;
        }
        
        System.out.print("Número do cenário a remover: ");
        try {
            int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (idx >= 0 && idx < names.size()) {
                String scenarioName = names.get(idx);
                domusControl.removeScenarioFromHouse(houseId, scenarioName);
                System.out.println("✓ Cenário \"" + scenarioName + "\" removido.");
            } else {
                System.out.println("Índice inválido.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
        }
        
        System.out.print("Pressione Enter para continuar...");
        scanner.nextLine();
    }
}