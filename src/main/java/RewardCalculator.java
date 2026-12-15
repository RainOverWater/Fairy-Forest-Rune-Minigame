public class RewardCalculator {
    // Calculates the amount of lumi earned from 1 round

    public int calculateReward(int correct, int incorrect) {
        // Validates that answer counts are not negative
        if (correct < 0 || incorrect < 0) {
            throw new IllegalArgumentException(
                    "Answer counts cannot be negative."
            );
        }

        // Cases depending on whether there were more correct guesses than incorrect
        if (correct > incorrect) {
            // Considers the number of correct vs incorrect guesses and multiplies the difference by 4.1
            // Rounds down for a whole number
            return (int) Math.floor((correct - incorrect) * 4.1);
        } else if (correct < incorrect) {
            // 5 lumi if there are more incorrect guesses
            return 5;

        } else {
            // Equal correct and incorrect guesses
            return 10;
        }
    }
}