package ui;

import java.util.Scanner;

import core.DomusControl;

public class OperateDevice 
{

    public boolean display (DomusControl domusControl, Scanner scanner, String houseID, String roomID, String deviceID)
    {
        UtilitiesUI.clearConsole();

        System.out.println("=== Menu de Operações do Dispositivo ===");
        System.out.println("Selecione uma opção:");
        System.out.println("1 - Ligar/Desligar Dispositivo");
        System.out.println("2 - Configurações do Dispositivo");
        System.out.println("3 - Ver Estado do Dispositivo");
        System.out.println("4 - Remover Dispositivo");
        System.out.println("0 - Voltar ao Menu Anterior");

        String option = scanner.nextLine().trim().toLowerCase();

        switch (option) 
        {
            case "0":
                return false;

            default:
                System.out.println("Opção inválida. Por favor, tente novamente.");
                break;
        }

        return true;
    }
}
