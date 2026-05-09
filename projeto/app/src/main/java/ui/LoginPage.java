package ui;

import java.util.Scanner;

import core.DomusControl;

public class LoginPage
{
    public boolean displayLoginPage(DomusControl domusControl, Scanner scan)
    {
        UtilitiesUI.clearConsole();

        System.out.println("Bem-vindo!");
        System.out.println("Insira o seu email e password para iniciar sessão.");

        System.out.println("Se ainda não tem uma conta, por favor crie uma nova conta ao inserir ´new´.");

        System.out.print("Email: ");
        String email = scan.nextLine();

        if (email.trim().equalsIgnoreCase("new")) 
        {
            CreateUser createUser = new CreateUser();
            createUser.displayCreateUserPage(domusControl, scan);
            return false;
        }

        System.out.print("Password: ");
        String password = scan.nextLine();

        if (domusControl.login(email, password)) 
        {
            return true;
        } 
        else     
        {
            
            System.out.println("Email ou password incorretos.");
            return false;
        }
    }
}