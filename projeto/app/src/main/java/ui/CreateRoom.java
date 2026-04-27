package ui;

import java.util.Scanner;

import core.DomusControl;

public class CreateRoom 
{
    public void display(DomusControl domusControl, Scanner scan, String houseId)
    {
        System.out.print("Nome da divisão: ");
        String roomName = scan.nextLine();

        domusControl.createRoomInHouse(houseId, roomName);

        System.out.println("Divisão criada com sucesso!");
    }
}