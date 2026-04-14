package ui;

import java.util.Scanner;

import core.*;
import place.*;


public class CreateHouse 
{
    private UtilitiesUI utilities = new UtilitiesUI();

    public void displayCreateHousePage(DomusControl domusControl)
    {
        Scanner scan = new Scanner(System.in);
        utilities.clearConsole();
        System.out.println("Criar Casa");
        System.out.println("Insira o endereço da casa que deseja criar: ");
        String address = scan.nextLine();

        House h = domusControl.createHouse(address);
        h.setAdminID(domusControl.getCurrentUser().getEmail());


        scan.close();
    }

    
}
