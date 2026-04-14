package ui;

import java.util.Scanner;

import core.DomusControl;

// import devices.*;
// import place.*;
// import user.*;

public class App 
{
    public static void main(String[] args) 
    {
        Scanner scan = new Scanner(System.in);
        DomusControl domusControl = new DomusControl();
        System.out.println("Bem-vindo ao DomusControl!");
        System.out.println("Insira o nome do ficheiro para carregar o estado do sistema (ou 'new' para iniciar um novo sistema): ");
        if (!scan.hasNextLine()) {
            System.out.println("Sem input disponível. A terminar aplicação.");
            scan.close();
            return;
        }
        String filename = scan.nextLine();
        
        if (!filename.equals("new")) 
        {
            try 
            {
                domusControl = DomusControl.loadStateFile(filename);
                System.out.println("Estado do sistema carregado com sucesso!");
            }
            catch (Exception e) 
            {
                System.out.println("Erro ao carregar estado do sistema: " + e.getMessage());
                System.out.println("A iniciar novo sistema em memória.");
                CreateUser createUser = new CreateUser();
                createUser.displayCreateUserPage(domusControl, scan);
            }
        } 
        else 
        {
            System.out.println("A iniciar novo sistema em memória.");
            CreateUser createUser = new CreateUser();
            createUser.displayCreateUserPage(domusControl, scan);
        }
        
        LoginPage loginPage = new LoginPage();
        while (scan.hasNextLine())
        {
            String command = scan.nextLine();
            if (command.equals("quit")) {
                break;
            }
            loginPage.displayLoginPage(scan);

        }
        String outputFile = filename.equals("new") ? "domus_state.dat" : filename;
        try {
            domusControl.saveStateFile(outputFile);
            System.out.println("Estado do sistema guardado em: " + outputFile);
        }
        catch (Exception e) {
            System.out.println("Erro ao guardar estado do sistema: " + e.getMessage());
        }


        scan.close();
    }
}

