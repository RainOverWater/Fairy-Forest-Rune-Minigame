public class RewardCalculator {

    public int calculateReward(int correct, int incorrect) {

        if (correct > incorrect) {
            return (int) Math.floor((correct - incorrect) * 4.1);
        } else if (correct < incorrect) {
            return 5;
        } else {
            return 10;
        }
    }
}