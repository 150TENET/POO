package ui;

import java.util.Scanner;

import core.DomusControl;
import user.User;

public class UserMainMenu 
{
    public void userMainMenu(DomusControl domusControl, Scanner scan) 
    {
        UtilitiesUI.clearConsole();

        System.out.println("===== MENU PRINCIPAL =====");

        User u = domusControl.getCurrentUser();
        u.listHouses(u.getHouseCount());

        System.out.println("quit - Guardar e sair");
        System.out.print("Escolha uma opção: ");
    }
}
