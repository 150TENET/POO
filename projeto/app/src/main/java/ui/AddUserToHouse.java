package ui;

import java.util.Scanner;
import core.DomusControl;

public class AddUserToHouse 
{
    public void display(DomusControl domusControl, Scanner scan, String houseID) 
    {
        System.out.print("Insira o email do utilizador que deseja adicionar à casa: ");
        String userEmail = scan.nextLine();

        if (domusControl.associateHouseToUser(userEmail, houseID)) 
        {
            System.out.println("Utilizador adicionado com sucesso à casa.");
        } 
        else 
        {
            System.out.println("Falha ao adicionar o utilizador à casa. Verifique se o email está correto e se o utilizador existe.");
        }
    }
}
