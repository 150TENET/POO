package ui;

import devices.*;
import place.*;
import user.*;

public class App {
    public static void main(String[] args) {

        // Criar administrador e uma casa
        Administrator admin = new Administrator("U1", "João Silva", "joao@email.com", "1234");
        House casa = admin.criarCasa("C1", "Rua do Exemplo, 1");

        // Criar divisão e adicionar dispositivo
        Room sala = admin.criarDivisao(casa, "D1", "Sala");
        Lamp lamp = new Lamp("L1", "Philips", "Hue", 9.0, 0, 3000);
        admin.adicionarDispositivo(sala, lamp);

        // Criar utilizador comum
        StandardUser user = new StandardUser("U2", "Maria Costa", "maria@email.com", "4321");
        user.criarCenario("Fora de Casa");

        // Ligar dispositivo
        lamp.switchState();
        lamp.setBrightness(70);

        // Mostrar resultados
        System.out.println(admin);
        System.out.println(user);
        System.out.println("Casa: " + casa);
        System.out.println("Divisão: " + sala);
        System.out.println("Dispositivo: " + lamp);
        System.out.println("Cenários do " + user.getNome() + ": " + user.getCenarios());
    }
}

