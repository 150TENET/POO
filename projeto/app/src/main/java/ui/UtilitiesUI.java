package ui;

import java.io.IOException;

public class UtilitiesUI 
{
    // public static void clearConsole() {
    //     try {
    //         if (System.getProperty("os.name").contains("Windows")) {
    //             // For Windows: Run 'cls' command
    //             new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
    //         } else {
    //             // For Linux/Unix/macOS: Run 'clear' command
    //             new ProcessBuilder("clear").inheritIO().start().waitFor();
    //         }
    //     } catch (IOException | InterruptedException ex) {
    //         // Fallback: Print multiple new lines if native command fails
    //         for (int i = 0; i < 50; i++) System.out.println();
    //     }
    // }

    public static void clearConsole() 
    {
        // This sequence: 
        // \033[H  -> Moves cursor to top left
        // \033[2J -> Clears the screen
        // \033[3J -> Clears the scrollback buffer (the "hidden" history)
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
    }

}
