package ui;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import core.DemoData;
import core.DomusControl;

public class App {

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setProperty("file.encoding", "UTF-8");

        Scanner scan = new Scanner(System.in);
        DomusControl domusControl = new DomusControl();

        System.out.println("╔══════════════════════════════╗");
        System.out.println("║      Bem-vindo ao DomusControl  ║");
        System.out.println("╚══════════════════════════════╝");
        System.out.println();
        System.out.println("Opções de arranque:");
        System.out.println("  new     - Iniciar sistema vazio");
        System.out.println("  demo    - Carregar dados de demonstração");
        System.out.println("  <nome>  - Carregar ficheiro JSON existente em data/<nome>.json");
        System.out.print("Escolha: ");

        String filename = scan.nextLine().trim();

        if (filename.equalsIgnoreCase("demo")) {
            DemoData.populate(domusControl);
            filename = "domus_demo";

        } else if (!filename.equalsIgnoreCase("new")) {
            // Try JSON first, then binary
            boolean loaded = false;

            try {
                domusControl = DomusControl.loadStateFileJson("data/" + filename + ".json");
                System.out.println("Estado JSON carregado com sucesso!");
                loaded = true;
            } catch (Exception e) {
                System.out.println("JSON não encontrado, a tentar binário...");
            }

            if (!loaded) {
                try {
                    domusControl = DomusControl.loadStateBinary("data/" + filename + ".bin");
                    System.out.println("Estado binário carregado com sucesso!");
                } catch (Exception e) {
                    System.out.println("Erro ao carregar estado: " + e.getMessage());
                    System.out.println("A iniciar sistema vazio.");
                    System.out.println("Crie um utilizador para começar.");
                    new CreateUser().displayCreateUserPage(domusControl, scan);
                }
            }
        } else {
            System.out.println("A iniciar novo sistema em memória.");
            System.out.println("Crie um utilizador para começar.");
            new CreateUser().displayCreateUserPage(domusControl, scan);
            System.out.print("Nome do ficheiro para guardar (ENTER = domus_state): ");
            String fn = scan.nextLine().trim();
            if (!fn.isBlank()) filename = fn;
            else               filename = "domus_state";
        }

        // Login loop
        LoginPage loginPage = new LoginPage();
        boolean loggedIn = false;
        while (!loggedIn) {
            loggedIn = loginPage.displayLoginPage(domusControl, scan);
            if (!loggedIn) System.out.println("Tente novamente.");
        }
        System.out.println("Entrou no sistema com sucesso.");

        // Main application loop
        boolean running = true;
        while (running) {
            UserMainMenu userMainMenu = new UserMainMenu();
            running = userMainMenu.display(domusControl, scan);
        }

        // Save on exit — both JSON and binary
        String jsonFile = "data/" + filename + ".json";
        String binFile  = "data/" + filename + ".bin";

        try {
            domusControl.saveStateFileJson(jsonFile);
            System.out.println("Estado guardado em JSON: " + jsonFile);
        } catch (Exception e) {
            System.out.println("Erro ao guardar JSON: " + e.getMessage());
        }

        try {
            domusControl.saveStateBinary(binFile);
            System.out.println("Estado guardado em binário: " + binFile);
        } catch (Exception e) {
            System.out.println("Erro ao guardar binário: " + e.getMessage());
        }

        scan.close();
    }
}