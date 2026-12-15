// Abstract base class that defines shared properties for minigames
public abstract class Task {

    // Stores the round duration and gameplay instructions as defined by each individual game
    private final int roundTime;
    private final String instructions;

    // Sets duration and instructions
    public Task(int roundTime, String instructions) {
        this.roundTime = roundTime;
        this.instructions = instructions;
    }

    // Returns the duration of the round in seconds
    public int getRoundTime() {
        return roundTime;
    }

    // Returns game instructions
    public String getInstructions() {
        return instructions;
    }
}