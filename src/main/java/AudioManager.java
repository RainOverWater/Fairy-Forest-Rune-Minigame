import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.util.Random;

public class AudioManager {

    private MediaPlayer musicPlayer;

    private final AudioClip correctSound;
    private final AudioClip wrongSound;

    private final Random random = new Random();

    // Loads short audio clips
    public AudioManager() {

        correctSound = new AudioClip(
                getClass().getResource(
                        "/sounds/CorrectGuess.mp3"
                ).toExternalForm()
        );

        wrongSound = new AudioClip(
                getClass().getResource(
                        "/sounds/WrongGuess.mp3"
                ).toExternalForm()
        );
    }

    // Plays background music, which is longer
    public void playTaskMusic() {

        stopMusic();

        // Selects a random number from the number of background music options.
        // This doesn't change so it's specified as 3.
        int track = random.nextInt(3) + 1;

        // Background music is all named the same way, so the randomly selected number is attached to the end
        String path = "/sounds/TaskMusic" + track + ".mp3";

        Media music = new Media(
                getClass().getResource(path).toExternalForm()
        );

        musicPlayer = new MediaPlayer(music);
        musicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        musicPlayer.setVolume(0.6);
        musicPlayer.play();
    }

    // Stops music
    public void stopMusic() {

        if (musicPlayer != null) {
            musicPlayer.stop();
            musicPlayer.dispose();
            musicPlayer = null;
        }
    }

    // Plays CorrectSound when players make a correct guess
    public void playCorrectSound() {
        correctSound.play();
    }

    // Plays WrongSound when players make an incorrect guess
    public void playWrongSound() {
        wrongSound.play();
    }
}