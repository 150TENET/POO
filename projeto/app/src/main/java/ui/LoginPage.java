package ui;

import java.util.Scanner;

public class LoginPage
{
    private UtilitiesUI utilities = new UtilitiesUI();

    public LoginPage()
    {
    }

    public void displayLoginPage()
    {
        try (Scanner scan = new Scanner(System.in)) {
            System.out.println("Bem-vindo!");
            System.out.println("Insira o seu email e password para iniciar sessão.");

            String email;
            String password;

            System.out.println("Email: ");
            email = scan.nextLine();
            
            System.out.println("Password: ");
            password = scan.nextLine();

            utilities.clearConsole();
            // processo de checar se esta presente na database

            System.out.println("Iniciando sessão para " + email + " com password " + password + "...");
            System.out.println("Sessão iniciada com sucesso!");
        }

    }



}
