package org.example;

public class App {
    public static void main(String[] args) {

        Casa casa = new Casa("C1", "Rua do Exemplo, 1");

        Divisao sala = new Divisao("D1", "Sala");
        Lampada lamp = new Lampada("L1", "Philips", "Hue", 9.0);

        lamp.ligar();
        lamp.setIntensidade(70);
        sala.adicionarDispositivo(lamp);
        casa.adicionarDivisao(sala);

        System.out.println("Casa: " + casa);
        System.out.println("Divisão: " + sala);
        System.out.println("Dispositivo: " + lamp);
    }
}