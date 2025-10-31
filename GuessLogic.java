import java.util.Random;

public class GuessLogic {
    private int numberToGuess;
    private int attempts;
    private final int maxNumber;
    private final Random random = new Random();

    public GuessLogic(int maxNumber) {
        this.maxNumber = maxNumber;
        this.numberToGuess = generateRandomNumber();
    }

    private int generateRandomNumber() { // Generate sesuai level
        return random.nextInt(maxNumber) + 1;
    }

    public boolean checkGuess(int guess) {
        attempts++;
        if (guess == numberToGuess) {
            System.out.println(" Selamat! Tebakan kamu benar dalam " + attempts + " percobaan.");
            return true;
        } else if (guess < numberToGuess) {
            System.out.println(" Terlalu kecil!");
        } else {
            System.out.println(" Terlalu besar!");
        }

        if (attempts == 3) {
            int hintRange = Math.max(1, numberToGuess - 2);
            int hintMax = Math.min(maxNumber, numberToGuess + 2);
            System.out.println("💡 Petunjuk: Angkanya antara " + hintRange + " dan " + hintMax + ".");
        }

        return false;
    }

    public int getAttempts() {
        return attempts;
    }

    public void reset() {
        this.numberToGuess = generateRandomNumber();
        this.attempts = 0;
    }
}
