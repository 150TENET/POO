package ui;

import java.util.Scanner;

import java.lang.System;

// import devices.*;
// import place.*;
// import user.*;

public class App {
    public static void main(String[] args) 
    {
        
        // load ficheiro
        
        
        Scanner scan = new Scanner(System.in);
        System.out.println("Bem-vindo!");
        System.out.println("Insira o seu email e password para iniciar sessão.");

        String email;
        String password;

        System.out.println("Email: ");
        email = scan.nextLine();
        
        System.out.println("Password: ");
        password = scan.nextLine();

        clearConsole();
        // processo de checar se esta presente na database

        System.out.println("Iniciando sessão para " + email + " com password " + password + "...");
        System.out.println("Sessão iniciada com sucesso!");

        scan.close();

    }

    public static void clearConsole() {
    try {
        if (System.getProperty("os.name").contains("Windows")) {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } else {
            new ProcessBuilder("clear").inheritIO().start().waitFor();
        }
    } catch (Exception e) {
        // Handle potential errors
        e.printStackTrace();
    }
}


}

