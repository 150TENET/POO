package ui;

import java.util.Scanner;

import core.DomusControl;

public class LoginPage
{
    public boolean displayLoginPage(DomusControl domusControl, Scanner scan)
    {
        System.out.println("Bem-vindo!");
        System.out.println("Insira o seu email e password para iniciar sessão.");

        System.out.print("Email: ");
        String email = scan.nextLine();

        System.out.print("Password: ");
        String password = scan.nextLine();

        if (domusControl.hasUser(email) && domusControl.getUser(email).login(email, password)) 
        {
            domusControl.setCurrentUser(email);
            return true;
        } 
        else     
        {
            System.out.println("Email ou password incorretos.");
            return false;
        }
    }
}