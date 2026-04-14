package ui;

import java.util.Scanner;

public class LoginPage
{
    private UtilitiesUI utilities = new UtilitiesUI();

    public LoginPage()
    {
    }

    public void displayLoginPage(Scanner scan)
    {
        System.out.println("Bem-vindo!");
        System.out.println("Insira o seu email e password para iniciar sessão.");

        String email;
        String password;

        System.out.println("Email: ");
        if (!scan.hasNextLine()) {
            System.out.println("Input terminado durante login.");
            return;
        }
        email = scan.nextLine();

        System.out.println("Password: ");
        if (!scan.hasNextLine()) {
            System.out.println("Input terminado durante login.");
            return;
        }
        password = scan.nextLine();

        utilities.clearConsole();
        // processo de checar se esta presente na database

        System.out.println("Iniciando sessão para " + email + " com password " + password + "...");
        System.out.println("Sessão iniciada com sucesso!");

    }



}
