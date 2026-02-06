import java.util.Scanner;

public class GuessingApp{
    public static void main(String[] args) {
        System.out.println("WELCOME TO GUESSING APP");
        GameConfig config=new GameConfig();
        config.show();
        Scanner sc=new Scanner(System.in);
        int attempts=0;
        int hintCount = 0;
        while(attempts<config.getMAX_ATTEMPTS()){
            System.out.println("Enter your guesses");
            int guess=sc.nextInt();
            attempts++;
            String result=GuessValidator.validateGuess(guess,config.getTargetNumber());
            System.out.println(result);

            if("CORRECT".equals(result)){
                break;
            }
            else{
                hintCount++;
                 if (hintCount <= 2) {
            System.out.println(
                HintService.generateHint(
                    config.getTargetNumber(),
                    hintCount
                )
            );
        }
            }
        }
    }
}