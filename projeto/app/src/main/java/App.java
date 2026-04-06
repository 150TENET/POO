package org.example;

public class App {
    public static void main(String[] args) {

        // Criar administrador e uma casa
        Administrador admin = new Administrador("U1", "João Silva", "joao@email.com", "1234");
        Casa casa = admin.criarCasa("C1", "Rua do Exemplo, 1");

        // Criar divisão e adicionar dispositivo
        Divisao sala = admin.criarDivisao(casa, "D1", "Sala");
        Lampada lamp = new Lampada("L1", "Philips", "Hue", 9.0);
        admin.adicionarDispositivo(sala, lamp);

        // Criar utilizador comum
        UtilizadorComum user = new UtilizadorComum("U2", "Maria Costa", "maria@email.com", "4321");
        user.criarCenario("Fora de Casa");

        // Ligar dispositivo
        lamp.ligar();
        lamp.setIntensidade(70);

        // Mostrar resultados
        System.out.println(admin);
        System.out.println(user);
        System.out.println("Casa: " + casa);
        System.out.println("Divisão: " + sala);
        System.out.println("Dispositivo: " + lamp);
        System.out.println("Cenários do " + user.getNome() + ": " + user.getCenarios());
    }
}

