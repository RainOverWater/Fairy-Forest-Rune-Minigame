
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

        // Select a random target rune
        selectedRune = runes.get(random.nextInt(runes.size()));

        // Create a list of rune options
        List<Rune> runeOptions = new ArrayList<>();

        runeOptions.add(selectedRune);

        // Add the remaining runes
        for (Rune rune : runes) {
            if (!rune.equals(selectedRune)) {
                runeOptions.add(rune);
            }
        }

        // Shuffle the options
        Collections.shuffle(runeOptions);

        return runeOptions;
    }

    // Checks the player's guess
    public boolean checkRune(Rune chosenRune) {

        return chosenRune.getID() == selectedRune.getID();
    }

    // Returns the target rune
    public Rune getSelectedRune() {
        return selectedRune;
    }
}
