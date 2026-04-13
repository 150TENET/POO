package ui;

import java.util.Scanner;

import java.lang.System;

// import devices.*;
// import place.*;
// import user.*;

import core.DomusControl;

public class App 
{
    public static void main(String[] args) 
    {
        UtilitiesUI utilities = new UtilitiesUI();
        DomusControl domusControl = new DomusControl();
        LoginPage loginPage = new LoginPage();

        Scanner scan = new Scanner(System.in);

        while (!(scan.nextLine().equals("quit")))
        {
            loginPage.displayLoginPage();

        }


        scan.close();
    }
}

