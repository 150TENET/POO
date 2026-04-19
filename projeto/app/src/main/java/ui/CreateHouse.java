package ui;

import java.util.Scanner;

import core.DomusControl;

public class CreateHouse 
{
    public void display(DomusControl domusControl, Scanner scan) 
    {
        System.out.print("ID da casa: ");
        String id = scan.nextLine();

        System.out.print("Morada: ");
        String address = scan.nextLine();

        domusControl.createHouse(id, address, domusControl.getCurrentUserString());

        System.out.println("Casa criada com sucesso!");
    }
}