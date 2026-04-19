package ui;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import core.DomusControl;

public class App 
{
    public static void main(String[] args) 
    {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setProperty("file.encoding", "UTF-8");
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
            System.out.println("Nenhum ficheiro carregado. A criar novo sistema.");
            System.out.println("Indique o nome do novo ficheiro para guardar o estado do sistema (ou 'domus_state.dat' para usar o nome por defeito): ");

            filename = scan.nextLine();

             if (filename.trim().isEmpty()) 
             {
                filename = "domus_state.dat";
            }

            System.out.println("Crie um utilizador para começar.");

            CreateUser createUser = new CreateUser();
            createUser.displayCreateUserPage(domusControl, scan);
        }

        LoginPage loginPage = new LoginPage();
        boolean loggedIn = false;

        while (!loggedIn) 
        {
            loggedIn = loginPage.displayLoginPage(domusControl, scan);

            if (!loggedIn) 
            {
                System.out.println("Tente novamente.");
            }
        }

        System.out.println("Entrou no sistema com sucesso.");

        boolean running = true;
        while (running)
        {
            UserMainMenu userMainMenu = new UserMainMenu();
            userMainMenu.userMainMenu(domusControl, scan);
            if (scan.nextLine().equals("quit")) 
            {
                running = false;
            }
        }



        // boolean running = true;

        // while (running) {
        //     System.out.println("\n===== MENU PRINCIPAL =====");
        //     System.out.println("1 - Criar casa");
        //     System.out.println("2 - Criar divisão");
        //     System.out.println("3 - Adicionar dispositivo");
        //     System.out.println("4 - Ligar dispositivo");
        //     System.out.println("5 - Desligar dispositivo");
        //     System.out.println("0 - Guardar e sair");
        //     System.out.print("Escolha uma opção: ");

        //     String option = scan.nextLine();

        //     switch (option) {
        //         case "1":
        //             CreateHouse createHouse = new CreateHouse();
        //             createHouse.display(domusControl, scan);
        //             break;

        //         case "2":
        //             CreateRoom createRoom = new CreateRoom();
        //             createRoom.display(domusControl, scan);
        //             break;

        //         case "3":
        //             AddDevice addDevice = new AddDevice();
        //             addDevice.display(domusControl, scan);
        //             break;

        //         case "4":
        //             OperateDevice operateDeviceOn = new OperateDevice();
        //             operateDeviceOn.turnOn(domusControl, scan);
        //             break;

        //         case "5":
        //             OperateDevice operateDeviceOff = new OperateDevice();
        //             operateDeviceOff.turnOff(domusControl, scan);
        //             break;

        //         case "0":
        //             running = false;
        //             break;

        //         default:
        //             System.out.println("Opção inválida.");
        //     }
        // }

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