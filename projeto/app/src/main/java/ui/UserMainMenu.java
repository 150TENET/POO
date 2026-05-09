package ui;

import java.util.Scanner;

import core.DomusControl;

public class UserMainMenu 
{
    public boolean display(DomusControl domusControl, Scanner scan) 
    {
        UtilitiesUI.clearConsole();
        
        System.out.println("===== MENU PRINCIPAL =====");

        String currentUserEmail = domusControl.getCurrentUser();
        if (currentUserEmail == null) {
            System.out.println("Nenhum utilizador autenticado.");
            return false;
        }

        System.out.println("Bem-vindo, " + currentUserEmail + "!");
        System.out.println("Selecione o numero de uma casa para gerir essa casa");
        System.out.println("0 - Criar nova casa");

        UtilitiesUI.displayList(domusControl.listHousesAddressOfUser(currentUserEmail));

        System.out.println("quit - Guardar e sair");
        System.out.println("────────────────────────────");
        System.out.print("Escolha uma opção: ");

        String option = scan.nextLine().trim().toLowerCase();

        switch (option) 
        {
            case "0":
                UtilitiesUI.clearConsole();
                CreateHouse createHouse = new CreateHouse();
                createHouse.display(domusControl, scan);
                UtilitiesUI.clearConsole();
                break;

            case "quit":
            case "exit":
            case "q":
                return false;

            default:
                try
                {
                    int selectedIndex = Integer.parseInt(option);
                    String selectedHouseString = domusControl.getHouseByIndex(selectedIndex, currentUserEmail);

                    HouseMainMenu houseMainMenu = new HouseMainMenu();

                    boolean inHouseMenu = true;

                    while (inHouseMenu)
                    {
                        inHouseMenu = houseMainMenu.display(domusControl, scan, selectedHouseString);
                    }
                }
                catch (NumberFormatException e)
                {
                    System.out.println("Opcao inválida.");
                }

        }

        return true;
    }
}
