public abstract class Task {

    private final int roundTime;
    private final String instructions;

    public Task(int roundTime, String instructions) {
        this.roundTime = roundTime;
        this.instructions = instructions;
    }

    public int getRoundTime() {
        return roundTime;
    }

    public String getInstructions() {
        return instructions;
    }
}