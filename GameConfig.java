import java.util.Random;

public class GameConfig{
    private final int MIN=1;
    private final int MAX=100;
    private final int MAX_ATTEMPTS=7;
    private final int MAX_HINTS=3;
    int targetNumber;

    public GameConfig() {
        Random random=new Random();
        this.targetNumber=random.nextInt(MAX-MIN+1)+MIN;
    }

   
    public int getMAX_ATTEMPTS() {
        return MAX_ATTEMPTS;
    }

    public int getMAX_HINTS() {
        return MAX_HINTS;
    }

    public int getTargetNumber() {
        return targetNumber;
    }

    public void show(){
        System.out.println("Guess a number between "+MIN+" and "+MAX);
        System.out.println("You have "+MAX_ATTEMPTS+" attempts");
        System.out.println("Hints will be given after providing wrong guesses\n");
    }


}