
import java.util.Scanner;

class GameController{
    public static boolean restartGame(Scanner scanner){
        System.out.println("Do you wnat to play again?");
        return scanner.nextLine().equalsIgnoreCase("yes");

    }
}