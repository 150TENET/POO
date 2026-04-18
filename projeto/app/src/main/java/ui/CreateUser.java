package ui;

import java.util.Scanner;

import core.DomusControl;

public class CreateUser 
{
    public void displayCreateUserPage(DomusControl domusControl, Scanner scan) 
    {
        System.out.println("Criar utilizador");

        System.out.print("Email: ");
        String email = scan.nextLine();

        System.out.print("Password: ");
        String password = scan.nextLine();

        domusControl.createStandardUser(email, password);

        System.out.println("Utilizador criado com sucesso!");
    }
}