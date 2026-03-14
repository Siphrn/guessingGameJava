import java.util.Random;
import java.util.Scanner;

public class Guessing {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Random r = new Random();
        Scanner scanner = new Scanner(System.in);
        final int correctNum = r.nextInt(1, 100);
        int guess = -1;
        int guesses = 0;

        while (guess != correctNum){
            System.out.print("Your guess: ");
            guess = scanner.nextInt();
            if (guess > correctNum){
                System.out.println("Too high!");
                guesses++;
            } else if (guess < correctNum){
                System.out.println("Too low!");
                guesses++;
            } else {
                guesses++;
                System.out.println("Correct! It took you " + guesses + " guesses.");
            }
        }

        scanner.close();

    }
}
