package ui;

import java.util.Scanner;

import core.DomusControl;
import user.User;

public class UserMainMenu 
{
    public boolean userMainMenu(DomusControl domusControl, Scanner scan) 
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

        System.out.println("0 - Criar nova casa");
        System.out.println("quit - Guardar e sair");
        System.out.print("Escolha uma opção: ");

        switch (scan.nextLine()) 
        {
            case "0":
                CreateHouse createHouse = new CreateHouse();
                createHouse.display(domusControl, scan);
                break;

            case "quit":
                return false;

        }

        return true;
    }
}
