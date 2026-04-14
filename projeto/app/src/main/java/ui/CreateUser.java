package ui;

import java.util.Scanner;

import core.DomusControl;
import user.User;

public class CreateUser 
{
    private UtilitiesUI utilities = new UtilitiesUI();

    public void displayCreateUserPage(DomusControl domusControl)
    {
        utilities.clearConsole();
        
        Scanner scan = new Scanner(System.in);

        System.out.println("Criar Utilizador");
        System.out.println("Insira o email do utilizador que deseja criar: ");
        String email = scan.nextLine();
        System.out.println("Insira a password do utilizador que deseja criar: ");
        String password = scan.nextLine();
        User u = domusControl.createUser(email, password);


        scan.close();
    }
    
}
