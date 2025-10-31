import java.util.Scanner;

public class GuessGame implements Playable {
    private static final Scanner input = new Scanner(System.in);
    private static int highScore = Integer.MAX_VALUE;

    /**
     *
     */
    @Override
    public void startGame() {
        System.out.println("=== GAME TEBAK ANGKA LEVEL UP ===");
        boolean playAgain;
        do {
            int maxNumber = pilihLevel();
            GuessLogic logic = new GuessLogic(maxNumber);
            long startTime = System.currentTimeMillis();

            System.out.println("Tebak angka antara 1 sampai " + maxNumber);
            boolean isCorrect = false;

            while (!isCorrect) {
                int guess = getUserInput();
                isCorrect = logic.checkGuess(guess);
            }

            long duration = (System.currentTimeMillis() - startTime) / 1000;
            System.out.println("Waktu bermain: " + duration + " detik.");

            if (logic.getAttempts() < highScore) {
                highScore = logic.getAttempts();
                System.out.println(" REKOR BARU! Percobaan tersedikit: " + highScore);
            } else {
                System.out.println("Rekor terbaik: " + highScore + " percobaan.");
            }

            System.out.print("Main lagi? (y/n): ");
            playAgain = input.next().equalsIgnoreCase("y");
            if (playAgain) System.out.println("\n Memulai ulang game...\n");

        } while (playAgain);

        System.out.println(" Terima kasih sudah bermain!");
    }

    /**
     *
     * @return menghasilkan angka benar
     */
    private int getUserInput() {
        System.out.print("Masukkan tebakan: ");
        while (!input.hasNextInt()) {
            System.out.print("Input harus angka! Coba lagi: ");
            input.next();
        }
        return input.nextInt();
    }

    private int pilihLevel() {
        System.out.println("\nPilih tingkat kesulitan:");
        System.out.println("1. Easy (1 - 10)");
        System.out.println("2. Medium (1 - 50)");
        System.out.println("3. Hard (1 - 100)");
        System.out.print("Pilihan: ");

        int level = input.nextInt();
        return switch (level) {
            case 1 -> 10;
            case 2 -> 50;
            case 3 -> 100;
            default -> {
                System.out.println("Level tidak valid, default Easy digunakan.");
                yield 10;
            }
        };
    }
}
