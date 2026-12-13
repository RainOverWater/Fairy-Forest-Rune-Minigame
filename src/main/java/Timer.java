import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;
import java.util.function.IntConsumer;

public class Timer {

    private int timeRemaining;
    private final int duration;
    private Timeline countdown;

    public Timer(int duration) {
        this.duration = duration;
        this.timeRemaining = duration;
    }

    public void start(IntConsumer onTick, Runnable onFinish) {

        stop();
        timeRemaining = duration;

        countdown = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> {

                    timeRemaining--;

                    onTick.accept(timeRemaining);

                    if (timeRemaining <= 0) {
                        stop();
                        onFinish.run();
                    }
                })
        );

        countdown.setCycleCount(Timeline.INDEFINITE);
        countdown.play();
    }

    public void stop() {
        if (countdown != null) {
            countdown.stop();
        }
    }

    public int getTimeRemaining() {
        return timeRemaining;
    }
}