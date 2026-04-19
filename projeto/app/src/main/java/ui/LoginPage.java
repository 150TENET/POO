package ui;

import java.util.Scanner;

import core.DomusControl;
import user.User;

public class LoginPage
{
    private final UtilitiesUI utilities = new UtilitiesUI();

    public boolean displayLoginPage(DomusControl domusControl, Scanner scan)
    {
        System.out.println("Bem-vindo!");
        System.out.println("Insira o seu email e password para iniciar sessão.");

        System.out.print("Email: ");
        String email = scan.nextLine();

        System.out.print("Password: ");
        String password = scan.nextLine();

        User user = domusControl.getUser(email);

        UtilitiesUI.clearConsole();

        if (user != null && user.login(email, password)) 
        {
            domusControl.setCurrentUser(user);
            System.out.println("Sessão iniciada com sucesso!");
            System.out.println("Bem-vindo, " + email + "!");
            return true;
        } 
        else     
        {
            System.out.println("Email ou password incorretos.");
            return false;
        }
    }
}