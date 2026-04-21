package ui;

import java.util.Scanner;

import core.DomusControl;

public class CreateRoom 
{
    public void display(DomusControl domusControl, Scanner scan) 
    {
        System.out.print("ID da casa: ");
        String houseId = scan.nextLine();

        this.display(domusControl, scan, houseId);
    }

    public void display(DomusControl domusControl, Scanner scan, String houseId)
    {
        System.out.print("ID da divisão: ");
        String roomId = scan.nextLine();

        System.out.print("Nome da divisão: ");
        String roomName = scan.nextLine();

        domusControl.addRoomToHouse(houseId, roomId, roomName);

        System.out.println("Divisão criada com sucesso!");
    }
}