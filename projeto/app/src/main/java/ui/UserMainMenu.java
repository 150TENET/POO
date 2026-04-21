package ui;

import java.util.Scanner;

import core.DomusControl;
import place.House;
import user.User;

public class UserMainMenu 
{
    public boolean display(DomusControl domusControl, Scanner scan) 
    {
        UtilitiesUI.clearConsole();

        System.out.println("===== MENU PRINCIPAL =====");

        String currentUserEmail = domusControl.getCurrentUserString();
        if (currentUserEmail == null) {
            System.out.println("Nenhum utilizador autenticado.");
            return false;
        }

        User u = domusControl.getCurrentUser();
        System.out.println("Bem-vindo, " + u.getEmail() + "!");
        System.out.println("As suas casas:");
        u.listHouses(u.getHouseCount());

        System.out.println("Selecione o numero de uma casa para gerir essa casa");
        System.out.println("0 - Criar nova casa");
        System.out.println("quit - Guardar e sair");
        System.out.print("Escolha uma opção: ");

        String option = scan.nextLine().trim();

        switch (option) 
        {
            case "0":
                CreateHouse createHouse = new CreateHouse();
                createHouse.display(domusControl, scan);
                break;

            case "quit":
                return false;

            default:
                try
                {
                    int selectedIndex = Integer.parseInt(option);
                    House selectedHouse = u.getHouseByIndex(selectedIndex);
                    
                    if (selectedHouse == null)
                    {
                        System.out.println("Casa inválida.");
                        return true;
                    }

                    System.out.println("Casa selecionada: " + selectedHouse.getId());
                }
                catch (NumberFormatException e)
                {
                    System.out.println("Opcao inválida.");
                }

        }

        return true;
    }
}
