package ui;

import java.util.Scanner;

import core.DomusControl;

public class CreateHouse 
{
    public void display(DomusControl domusControl, Scanner scan) 
    {
        System.out.print("Insira a sua morada: ");
        String address = scan.nextLine();

        domusControl.createHouse(address, domusControl.getCurrentUserString());

        System.out.println("Casa criada com sucesso!");
    }
}