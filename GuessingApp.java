import java.util.Scanner;

public class GuessingApp {

    public static void main(String[] args) throws InvalidInputException {

        System.out.println("WELCOME TO GUESSING APP");
        
        Scanner sc = new Scanner(System.in); // ✅ moved up
        boolean restart;       
         do{
        System.out.println("Enter Player Name");
        String player = sc.nextLine();

        GameConfig config = new GameConfig();
        config.show();

        int attempts = 0;
        int hintCount = 0;
        boolean win = false;
       
        while (attempts < config.getMAX_ATTEMPTS()) {

            System.out.println("Enter your guess:");
            int guess = ValidationService.validateInput(sc.nextLine());
            attempts++;

            String result = GuessValidator.validateGuess(
                guess,
                config.getTargetNumber()
            );

            if (!"CORRECT".equals(result)
                    && hintCount < config.getMAX_HINTS()) {

                hintCount++;
                System.out.println(
                    HintService.generateHint(
                        config.getTargetNumber(),
                        hintCount
                    )
                );
            }

            System.out.println(result);

            if ("CORRECT".equals(result)) {
                win = true; // ✅ important fix
                break;
            }
        }

        StorageService.saveResult(player, attempts, win);
        restart=GameController.restartGame(sc);
        sc.close(); // ✅ good practice
    }while(restart);
    }
}
