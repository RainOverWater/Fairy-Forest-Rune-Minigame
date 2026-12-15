public class Player {
    // Lumi is in-game currency
    private int lumi;

    // When the application is opened, player's lumi is automatically set to 0
    // This does not save. Restarting the application resets the player's lumi

    public Player() {
        this.lumi = 0;
    }

    // Returns the player's current amount of lumi
    public int getLumi() {
        return lumi;
    }


    public void addLumi(int amount) {
        // Lumi can only increase. This checks to make sure no negative value are added
        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Lumi earned cannot be negative."
            );
        }

        // Also checks to make sure the balance hasn't exceeded the max int value
        if (amount > Integer.MAX_VALUE - lumi) {
            throw new ArithmeticException(
                    "Lumi balance exceeds the maximum allowed value."
            );
        }

        lumi += amount;
    }
}