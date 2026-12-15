import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;
import java.util.function.IntConsumer;

// Manages the countdown timer for the game
public class Timer {

    private int timeRemaining;
    private final int duration;
    private Timeline countdown;

    // Sets timer based on the duration of the minigame
    public Timer(int duration) {
        this.duration = duration;
        this.timeRemaining = duration;
    }

    public void start(IntConsumer onTick, Runnable onFinish) {

        // Stops any countdowns just in case and resets timer
        stop();
        timeRemaining = duration;

        // Creates a new timeline that updates every second
        countdown = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> {

                    // Decreases the remaining time by one second
                    timeRemaining--;

                    onTick.accept(timeRemaining);

                    // Checks if time has run out
                    if (timeRemaining <= 0) {
                        stop();
                        onFinish.run();
                    }
                })
        );

        countdown.setCycleCount(Timeline.INDEFINITE);

        // Starts countdown
        countdown.play();
    }

    // Stops the countdown
    public void stop() {

        // Checks that a countdown is there
        if (countdown != null) {
            countdown.stop();
        }
    }

    // Returns integer value of the remaining time left in the round
    public int getTimeRemaining() {
        return timeRemaining;
    }
}