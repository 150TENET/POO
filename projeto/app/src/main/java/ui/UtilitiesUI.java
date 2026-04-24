package ui;

import java.util.ArrayList;

public class UtilitiesUI 
{
    public static void clearConsole() 
    {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
    }

    public static void displayList (ArrayList<String> list) 
    {
        if (list.isEmpty()) 
        {
            System.out.println("Nenhum item para mostrar.");
        } 
        else 
        {
            for (int i = 0; i < list.size(); i++) 
            {
                System.out.println((i + 1) + " - " + list.get(i));
            }
        }
    }

}
