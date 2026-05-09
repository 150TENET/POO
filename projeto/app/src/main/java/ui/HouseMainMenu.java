package ui;

import java.util.ArrayList;
import java.util.Scanner;

import core.DomusControl;

/**
 * Main menu for a selected house.
 * Covers Tier 1-3: rooms, statistics, automations, schedules, scenarios.
 */
public class HouseMainMenu {

    public boolean display(DomusControl domusControl, Scanner scan, String houseID) {
        ArrayList<String> roomList = domusControl.listRoomsInHouse(houseID);

        UtilitiesUI.clearConsole();
        System.out.println("===== MENU DA CASA =====");
        System.out.println("Morada: "        + domusControl.getHouseAddress(houseID));
        System.out.println("Administrador: " + domusControl.getHouseAdminId(houseID));
        System.out.println("Hora simulada: " + domusControl.getSimulatedTime());
        System.out.println();
        System.out.println("── Divisões ──");
        System.out.println("0 - Criar divisão");
        UtilitiesUI.displayList(roomList);
        System.out.println();
        System.out.println("── Funcionalidades ──");
        System.out.println("s - Estatísticas");
        System.out.println("a - Automações");
        System.out.println("e - Escalonamentos");
        System.out.println("c - Cenários");
        System.out.println("t - Avançar tempo");
        System.out.println("q - Voltar ao menu anterior");
        System.out.print("Escolha uma opção: ");

        String option = scan.nextLine().trim().toLowerCase();

        switch (option) {
            case "exit", "q", "quit" -> { return false; }

            case "0" -> {
                UtilitiesUI.clearConsole();
                new CreateRoom().display(domusControl, scan, houseID);
            }

            case "s" -> new StatisticsMenu().display(domusControl, scan, houseID);

            case "a" -> new AutomationMenu().display(domusControl, scan, houseID);

            case "e" -> new ScheduleMenu().display(domusControl, scan, houseID);

            case "c" -> new ScenarioMenu().display(domusControl, scan, houseID);

            case "t" -> {
                System.out.print("Minutos a avançar: ");
                try {
                    int min = Integer.parseInt(scan.nextLine().trim());
                    domusControl.advanceTime(min);
                } catch (NumberFormatException ex) {
                    System.out.println("Valor inválido.");
                }
                System.out.println("Prima ENTER para continuar...");
                scan.nextLine();
            }

            default -> {
                // Treat as room index
                String selectedRoomName = UtilitiesUI.selectFromListIndex(roomList, option);
                if (selectedRoomName == null) break;

                String selectedRoomID = domusControl.getRoomIDByName(houseID, selectedRoomName);
                RoomsMainMenu roomsMenu = new RoomsMainMenu();
                boolean inRoomMenu = true;
                while (inRoomMenu) {
                    inRoomMenu = roomsMenu.display(domusControl, scan, houseID, selectedRoomID);
                }
            }
        }

        return true;
    }
}