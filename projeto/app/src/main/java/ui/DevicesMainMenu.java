package ui;

import java.util.Scanner;

import core.DomusControl;

public class DevicesMainMenu 
{
    public boolean display (DomusControl domusControl, Scanner scanner, String houseID, String roomID)
    {
        UtilitiesUI.clearConsole();

        System.out.println("=== Menu Principal de Dispositivos ===");
        System.out.println("Selecione uma opção:");
        System.out.println("0. Adicionar Dispositivos");

        UtilitiesUI.displayList(null);
        return true;

    }    
}
