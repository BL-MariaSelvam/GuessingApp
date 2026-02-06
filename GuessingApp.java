import java.util.Scanner;

public class GuessingApp{
    public static void main(String[] args) throws InvalidInputException {
        System.out.println("WELCOME TO GUESSING APP");
        GameConfig config=new GameConfig();
        config.show();
        Scanner sc=new Scanner(System.in);
        int attempts=0;
        int hintCount = 0;
        while(attempts<config.getMAX_ATTEMPTS()){
            System.out.println("Enter your guesses");
            int guess=ValidationService.validateInput(sc.nextLine());
            attempts++;
            String result=GuessValidator.validateGuess(guess,config.getTargetNumber());
           
            if((!"CORRECT".equals(result)) && hintCount<config.getMAX_HINTS()){
                hintCount++;
               System.out.println(
                HintService.generateHint(
                    config.getTargetNumber(),
                    hintCount
                )
            );
            }
            System.out.println(result);

            if("CORRECT".equals(result)){
                break;
            }
            }
    }
        }   