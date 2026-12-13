public class Player {
    // Lumi is in-game currency
    private int lumi;

    public Player() {
        this.lumi = 0;
    }

    public int getLumi() {
        return lumi;
    }

    public void addLumi(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Lumi earned cannot be negative."
            );
        }

        lumi += amount;
    }
}