import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Collections;

// Game logic
public class RuneGame extends Task {

    private final List<Rune> runes;
    private Rune selectedRune;

    private int correctAnswers = 0;
    private int incorrectAnswers = 0;

   private final Random random = new Random();

    // Sends round duration and instructions to Task
    // First parameter is the duration of time in seconds
    public RuneGame() {
        super(40, "Match as many runes as you can to the one inscribed within the time limit.");

        runes = new ArrayList<>();

        // Runes are named the same way from D-O, so this counts down from D instead of listing each individual path
        for (char letter = 'D'; letter <= 'O'; letter++) {
            runes.add(new Rune(
                    "rune" + letter,
                    "/images/Rune " + letter + ".png"
            ));
        }
    }
    // Generates a new round
    public List<Rune> startRound() {

        // Randomly select the target rune
        selectedRune = runes.get(random.nextInt(runes.size()));

        // Create a list of possible answers
        List<Rune> runeOptions = new ArrayList<>();

        // Guarantee that the correct answer is an option
        runeOptions.add(selectedRune);

        // Add four other unique runes
        while (runeOptions.size() < 5) {
            Rune randomRune = runes.get(random.nextInt(runes.size()));

            if (!runeOptions.contains(randomRune)) {
                runeOptions.add(randomRune);
            }
        }

        Collections.shuffle(runeOptions);

        return runeOptions;
    }


    // Checks the player's guess
    public boolean checkRune(Rune chosenRune) {

        if (chosenRune.getID().equals(selectedRune.getID())) {
            correctAnswers++;
            return true;
        } else {
            incorrectAnswers++;
            return false;
        }
    }
    // Returns the target rune
    public Rune getSelectedRune() {
        return selectedRune;
    }
    // Returns integer value of correct answers
    public int getCorrectAnswers() {
        return correctAnswers;
    }
    // Returns integer value of incorrect answers
    public int getIncorrectAnswers() {
        return incorrectAnswers;
    }
}
