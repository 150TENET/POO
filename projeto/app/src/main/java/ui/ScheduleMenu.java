package ui;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import core.Action;
import core.DomusControl;
import core.Schedule;
import core.ScheduleCatalog;
import core.ScheduleCatalog.ScheduleTemplate;

/**
 * Tier 3 — Schedule management UI.
 * 
 * Permite ao administrador:
 * - Criar escalonamentos a partir de um catálogo pré-definido
 * - Avaliar escalonamentos agora
 * - Avançar tempo e disparar escalonamentos
 * - Remover escalonamentos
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
                System.out.println("Escalonamentos existentes:");
                for (int i = 0; i < names.size(); i++) {
                    System.out.println("  " + (i + 1) + ". " + names.get(i));
                }
            }

            System.out.println();
            System.out.println("1 - Criar novo escalonamento");
            System.out.println("2 - Avançar tempo e disparar escalonamentos");
            System.out.println("3 - Avaliar escalonamentos para hora atual");
            System.out.println("4 - Remover escalonamento");
            System.out.println("0 - Voltar ao menu anterior");
            System.out.println("────────────────────────────");
            System.out.print("Escolha uma opção: ");

            String opt = scanner.nextLine().trim();

            switch (opt) {
                case "0" -> running = false;
                case "1" -> criarEscalonamento(domusControl, scanner, houseId);
                case "2" -> avancarTempo(domusControl, scanner, houseId);
                case "3" -> avaliarEscalonamentos(domusControl, scanner, houseId);
                case "4" -> removerEscalonamento(domusControl, scanner, houseId);
                default -> {
                    System.out.println("Opção inválida.");
                    pause(scanner);
                }
            }
        }
    }

    /**
     * Permite criar um novo escalonamento a partir do catálogo
     */
    private void criarEscalonamento(DomusControl domusControl, Scanner scanner, String houseId) {
        UtilitiesUI.clearConsole();
        System.out.println("===== CRIAR ESCALONAMENTO =====");
        System.out.println();

        // Mostrar catálogo
        List<ScheduleTemplate> catalog = ScheduleCatalog.getCatalog();
        System.out.println("Escalonamentos disponíveis:");
        for (int i = 0; i < catalog.size(); i++) {
            ScheduleTemplate t = catalog.get(i);
            System.out.println((i + 1) + ". " + t.name);
            System.out.println("   " + t.description);
            System.out.println("   ⏰ Hora: " + formatTime(t.time) + 
                             (t.recurring ? " (diariamente)" : " (uma vez)"));
            System.out.println();
        }

        System.out.print("Seleccione o escalonamento (número): ");
        try {
            int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (idx < 0 || idx >= catalog.size()) {
                System.out.println("✗ Índice inválido.");
                pause(scanner);
                return;
            }

            ScheduleTemplate selectedTemplate = catalog.get(idx);
            System.out.println();
            System.out.println("✓ Selecionado: " + selectedTemplate.name);
            System.out.println();

            // Pedir confirmação e criar
            System.out.println("Descrição: " + selectedTemplate.description);
            System.out.println("Hora: " + formatTime(selectedTemplate.time) + 
                             (selectedTemplate.recurring ? " (diariamente)" : " (uma vez)"));
            System.out.println();
            
            System.out.print("Deseja criar este escalonamento? (s/n): ");
            String confirm = scanner.nextLine().trim().toLowerCase();
            
            if (confirm.equals("s") || confirm.equals("sim")) {
                // Criar ação simples para o escalonamento
                Action action = () -> System.out.println("🔔 Escalonamento disparado: " + selectedTemplate.name);
                Schedule schedule = new Schedule(
                    selectedTemplate.name,
                    selectedTemplate.time,
                    selectedTemplate.recurring,
                    action
                );
                
                domusControl.addScheduleToHouse(houseId, schedule);
                System.out.println("✓ Escalonamento \"" + selectedTemplate.name + "\" criado com sucesso!");
            } else {
                System.out.println("Operação cancelada.");
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Entrada inválida.");
        }
        pause(scanner);
    }

    /**
     * Avança o tempo simulado e dispara escalonamentos
     */
    private void avancarTempo(DomusControl domusControl, Scanner scanner, String houseId) {
        UtilitiesUI.clearConsole();
        System.out.println("===== AVANÇAR TEMPO =====");
        System.out.println("Hora atual: " + domusControl.getSimulatedTime());
        System.out.println();

        System.out.print("Minutos a avançar: ");
        try {
            int minutes = Integer.parseInt(scanner.nextLine().trim());
            if (minutes < 0) {
                System.out.println("✗ O valor deve ser positivo.");
                pause(scanner);
                return;
            }
            
            domusControl.advanceTime(minutes);
            System.out.println();
            System.out.println("✓ Tempo avançado para: " + domusControl.getSimulatedTime());
            System.out.println();

            // Avaliar escalonamentos após avançar tempo
            List<String> fired = domusControl.evaluateSchedulesForHouse(houseId);
            if (!fired.isEmpty()) {
                System.out.println("Escalonamentos que dispararam:");
                fired.forEach(n -> System.out.println("  ✓ " + n));
            } else {
                System.out.println("Nenhum escalonamento disparou.");
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Entrada inválida.");
        }
        pause(scanner);
    }

    /**
     * Avalia todos os escalonamentos para a hora atual
     */
    private void avaliarEscalonamentos(DomusControl domusControl, Scanner scanner, String houseId) {
        UtilitiesUI.clearConsole();
        System.out.println("===== AVALIAR ESCALONAMENTOS =====");
        System.out.println("Hora atual: " + domusControl.getSimulatedTime());
        System.out.println();

        List<String> fired = domusControl.evaluateSchedulesForHouse(houseId);
        if (fired.isEmpty()) {
            System.out.println("Nenhum escalonamento dispara na hora atual.");
        } else {
            System.out.println("Escalonamentos que dispararam:");
            fired.forEach(n -> System.out.println("  ✓ " + n));
        }
        pause(scanner);
    }

    /**
     * Remove um escalonamento
     */
    private void removerEscalonamento(DomusControl domusControl, Scanner scanner, String houseId) {
        UtilitiesUI.clearConsole();
        System.out.println("===== REMOVER ESCALONAMENTO =====");
        System.out.println();

        List<String> names = domusControl.listScheduleNamesForHouse(houseId);
        if (names.isEmpty()) {
            System.out.println("Sem escalonamentos para remover.");
            pause(scanner);
            return;
        }

        System.out.println("Escalonamentos:");
        for (int i = 0; i < names.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + names.get(i));
        }
        System.out.println();

        System.out.print("Número do escalonamento a remover: ");
        try {
            int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (idx >= 0 && idx < names.size()) {
                String plainName = names.get(idx).split(" @ ")[0];
                domusControl.removeScheduleFromHouse(houseId, plainName);
                System.out.println("✓ Escalonamento removido.");
            } else {
                System.out.println("✗ Índice inválido.");
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Entrada inválida.");
        }
        pause(scanner);
    }

    /**
     * Formata uma LocalTime para HH:mm
     */
    private String formatTime(LocalTime time) {
        return time.format(DateTimeFormatter.ofPattern("HH:mm"));
    }

    private void pause(Scanner scanner) {
        System.out.println("\nPrima ENTER para continuar...");
        scanner.nextLine();
    }
}