package ui;

import java.util.Scanner;

import core.DomusControl;
import user.User;

public class CreateUser 
{
    private UtilitiesUI utilities = new UtilitiesUI();

    public void displayCreateUserPage(DomusControl domusControl, Scanner scan)
    {
        utilities.clearConsole();

        System.out.println("Criar Utilizador");
        System.out.println("Insira o email do utilizador que deseja criar: ");
        if (!scan.hasNextLine()) {
            System.out.println("Input terminado durante criação de utilizador.");
            return;
        }
        String email = scan.nextLine();
        System.out.println("Insira a password do utilizador que deseja criar: ");
        if (!scan.hasNextLine()) {
            System.out.println("Input terminado durante criação de utilizador.");
            return;
        }
        String password = scan.nextLine();
        domusControl.createUser(email, password);
    }
    
}
