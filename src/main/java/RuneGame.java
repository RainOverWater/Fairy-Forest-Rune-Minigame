
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Collections;

public class RuneGame {

    private List<Rune> runes;
    private int roundTime = 90;
    private String instructions = "";
    private Rune selectedRune;

    Random random = new Random();

    public RuneGame() {
        runes = new ArrayList<>();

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
        return chosenRune.getID().equals(selectedRune.getID());
    }
    // Returns the target rune
    public Rune getSelectedRune() {
        return selectedRune;
    }
}
