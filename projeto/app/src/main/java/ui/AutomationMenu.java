package ui;

import java.util.List;
import java.util.Scanner;

import core.Automation;
import core.AutomationCatalog;
import core.AutomationCatalog.AutomationTemplate;
import core.DomusControl;
import devices.Device;

/**
 * Tier 3 — Automation management UI.
 * 
 * Permite ao administrador:
 * - Criar automações a partir de um catálogo pré-definido
 * - Avaliar automações agora
 * - Remover automações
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
            if (!names.isEmpty()) {
                System.out.println("Automações existentes:");
                for (int i = 0; i < names.size(); i++) {
                    System.out.println("  " + (i + 1) + ". " + names.get(i));
                }
            } else {
                System.out.println("(sem automações definidas)");
            }

            System.out.println();
            System.out.println("1 - Criar nova automação");
            System.out.println("2 - Avaliar todas as automações agora");
            System.out.println("3 - Remover automação");
            System.out.println("0 - Voltar ao menu anterior");
            System.out.println("────────────────────────────");
            System.out.print("Escolha uma opção: ");

            String opt = scanner.nextLine().trim();

            switch (opt) 
            {
                case "q", "quit", "exit" -> running = false;
                case "0" -> running = false;
                case "1" -> criarAutomacao(domusControl, scanner, houseId);
                case "2" -> avaliarAutomacoes(domusControl, scanner, houseId);
                case "3" -> removerAutomacao(domusControl, scanner, houseId);
                default  -> {
                    System.out.println("Opção inválida.");
                    pause(scanner);
                }
            }
        }
    }

    /**
     * Permite criar uma nova automação a partir do catálogo
     */
    private void criarAutomacao(DomusControl domusControl, Scanner scanner, String houseId) {
        UtilitiesUI.clearConsole();
        System.out.println("===== CRIAR AUTOMAÇÃO =====");
        System.out.println();

        // Mostrar catálogo
        List<AutomationTemplate> catalog = AutomationCatalog.getCatalog();
        System.out.println("Automações disponíveis:");
        for (int i = 0; i < catalog.size(); i++) {
            AutomationTemplate t = catalog.get(i);
            System.out.println((i + 1) + ". " + t.name);
            System.out.println("   " + t.description);
        }

        System.out.print("\nSeleccione a automação (número): ");
        String choice = scanner.nextLine().trim();

        try {
            int idx = Integer.parseInt(choice) - 1;
            if (idx < 0 || idx >= catalog.size()) {
                System.out.println("Opção inválida.");
                pause(scanner);
                return;
            }

            AutomationTemplate template = catalog.get(idx);
            System.out.println("\n✓ Selecionada: " + template.name);

            // Mostrar sensores disponíveis
            System.out.println("\nSensores disponíveis na casa:");
            List<String> sensorIds = listAllSensorsInHouse(domusControl, houseId);
            
            if (sensorIds.isEmpty()) {
                System.out.println("Nenhum sensor encontrado na casa!");
                pause(scanner);
                return;
            }

            for (int i = 0; i < sensorIds.size(); i++) {
                String sensorId = sensorIds.get(i);
                String sensorName = getDeviceNameFromId(domusControl, houseId, sensorId);
                System.out.println((i + 1) + ". " + sensorName + " (ID: " + sensorId + ")");
            }

            System.out.print("\nSeleccione o sensor (número): ");
            String sensorChoice = scanner.nextLine().trim();
            int sensorIdx = Integer.parseInt(sensorChoice) - 1;

            if (sensorIdx < 0 || sensorIdx >= sensorIds.size()) {
                System.out.println("Sensor inválido.");
                pause(scanner);
                return;
            }

            String selectedSensorId = sensorIds.get(sensorIdx);

            // Mostrar dispositivos de ação disponíveis
            System.out.println("\nDispositivos para accionar (atuadores):");
            List<String> deviceIds = listAllActuatorsInHouse(domusControl, houseId);
            
            if (deviceIds.isEmpty()) {
                System.out.println("Nenhum dispositivo de ação encontrado!");
                pause(scanner);
                return;
            }

            for (int i = 0; i < deviceIds.size(); i++) {
                String devId = deviceIds.get(i);
                String devName = getDeviceNameFromId(domusControl, houseId, devId);
                System.out.println((i + 1) + ". " + devName + " (ID: " + devId + ")");
            }

            System.out.print("\nSeleccione o dispositivo a accionar (número): ");
            String deviceChoice = scanner.nextLine().trim();
            int deviceIdx = Integer.parseInt(deviceChoice) - 1;

            if (deviceIdx < 0 || deviceIdx >= deviceIds.size()) {
                System.out.println("Dispositivo inválido.");
                pause(scanner);
                return;
            }

            String selectedDeviceId = deviceIds.get(deviceIdx);

            // Criar automação
            Automation automation = AutomationCatalog.createAutomationFromTemplate(
                    domusControl, houseId, template, selectedSensorId, selectedDeviceId
            );

            if (automation != null) {
                domusControl.addAutomationToHouse(houseId, automation);
                System.out.println("\n✓ Automação \"" + template.name + "\" criada com sucesso!");
            } else {
                System.out.println("\n✗ Erro ao criar automação. Verifique os dispositivos selecionados.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
        }

        pause(scanner);
    }

    /**
     * Avalia todas as automações agora
     */
    private void avaliarAutomacoes(DomusControl domusControl, Scanner scanner, String houseId) {
        UtilitiesUI.clearConsole();
        System.out.println("===== AVALIAR AUTOMAÇÕES =====");
        System.out.println();

        List<String> fired = domusControl.evaluateAutomationsForHouse(houseId);
        if (fired.isEmpty()) {
            System.out.println("Nenhuma automação disparou (condições não satisfeitas).");
        } else {
            System.out.println("Automações que dispararam:");
            fired.forEach(n -> System.out.println("  ✓ " + n));
        }

        pause(scanner);
    }

    /**
     * Remove uma automação existente
     */
    private void removerAutomacao(DomusControl domusControl, Scanner scanner, String houseId) {
        UtilitiesUI.clearConsole();
        System.out.println("===== REMOVER AUTOMAÇÃO =====");
        System.out.println();

        List<String> names = domusControl.listAutomationNamesForHouse(houseId);
        if (names.isEmpty()) {
            System.out.println("Sem automações para remover.");
            pause(scanner);
            return;
        }

        System.out.println("Automações:");
        for (int i = 0; i < names.size(); i++) {
            System.out.println((i + 1) + ". " + names.get(i));
        }

        System.out.print("\nNúmero da automação a remover: ");
        try {
            int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (idx >= 0 && idx < names.size()) {
                String plainName = names.get(idx).split(" @ ")[0];
                domusControl.removeAutomationFromHouse(houseId, plainName);
                System.out.println("✓ Automação removida.");
            } else {
                System.out.println("Índice inválido.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
        }

        pause(scanner);
    }

    /**
     * Lista todos os sensores disponíveis na casa
     */
    private List<String> listAllSensorsInHouse(DomusControl domusControl, String houseId) {
        List<String> sensorIds = new java.util.ArrayList<>();
        List<String> roomIds = domusControl.listRoomIDsInHouse(houseId);

        for (String roomId : roomIds) {
            List<String> deviceIds = domusControl.listDevicesInRoom(houseId, roomId);
            for (String deviceId : deviceIds) {
                Device dev = domusControl.getDeviceInternalFromRoom(houseId, roomId, deviceId);
                if (dev != null && isSensor(dev)) {
                    sensorIds.add(deviceId);
                }
            }
        }

        return sensorIds;
    }

    /**
     * Lista todos os atuadores (dispositivos que podem ser acionados) da casa
     */
    private List<String> listAllActuatorsInHouse(DomusControl domusControl, String houseId) {
        List<String> actuatorIds = new java.util.ArrayList<>();
        List<String> roomIds = domusControl.listRoomIDsInHouse(houseId);

        for (String roomId : roomIds) {
            List<String> deviceIds = domusControl.listDevicesInRoom(houseId, roomId);
            for (String deviceId : deviceIds) {
                Device dev = domusControl.getDeviceInternalFromRoom(houseId, roomId, deviceId);
                if (dev != null && isActuator(dev)) {
                    actuatorIds.add(deviceId);
                }
            }
        }

        return actuatorIds;
    }

    /**
     * Verifica se um dispositivo é um sensor
     */
    private boolean isSensor(Device dev) {
        String className = dev.getClass().getSimpleName();
        return className.endsWith("Sensor");
    }

    /**
     * Verifica se um dispositivo é um atuador (pode ser ligado/desligado ou controlado)
     */
    private boolean isActuator(Device dev) {
        String className = dev.getClass().getSimpleName();
        // Sensores não são atuadores
        if (className.endsWith("Sensor")) return false;
        // Qualquer outro dispositivo é considerado atuador
        return true;
    }

    /**
     * Obtém o nome de um dispositivo a partir do seu ID
     */
    private String getDeviceNameFromId(DomusControl domusControl, String houseId, String deviceId) {
        List<String> roomIds = domusControl.listRoomIDsInHouse(houseId);
        for (String roomId : roomIds) {
            Device dev = domusControl.getDeviceInternalFromRoom(houseId, roomId, deviceId);
            if (dev != null) {
                return dev.getName();
            }
        }
        return deviceId;
    }

    private void pause(Scanner scanner) {
        System.out.println("\nPrima ENTER para continuar...");
        scanner.nextLine();
    }
}