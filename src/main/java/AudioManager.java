import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class AudioManager {

    private MediaPlayer musicPlayer;

    private final AudioClip correctSound;
    private final AudioClip wrongSound;


    // Loads short audio clips
    public AudioManager() {

        correctSound = loadSound("/sounds/CorrectGuess.mp3");
        wrongSound = loadSound("/sounds/WrongGuess.mp3");
    }

    // Loads sound effects and handles missing or invalid audio files
    private AudioClip loadSound(String path) {
        try {
            URL resource = getClass().getResource(path);

            // Checks that the sound file exists
            if (resource == null) {
                throw new IllegalArgumentException(
                        "Sound file not found: " + path
                );
            }

            return new AudioClip(resource.toExternalForm());

        } catch (IllegalArgumentException | MediaException e) {
            System.err.println(e.getMessage());
            return null;
        }
    }

    // Plays background music, which is longer
    // Plays background music, which is longer
    public void playTaskMusic() {

        stopMusic();

        // Creates a list of background music options
        List<Integer> tracks = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            tracks.add(i);
        }

        // Randomizes the order in which music tracks are attempted
        Collections.shuffle(tracks);

        // Attempts to load each track until one succeeds
        for (int track : tracks) {

            String path = "/sounds/TaskMusic" + track + ".mp3";

            try {
                URL resource = getClass().getResource(path);

                // Verifies that the music file exists
                if (resource == null) {
                    throw new IllegalArgumentException(
                            "Music file not found: " + path
                    );
                }

                Media music = new Media(resource.toExternalForm());

                musicPlayer = new MediaPlayer(music);
                musicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
                musicPlayer.setVolume(0.6);

                // Handles errors that occur during media playback
                MediaPlayer currentPlayer = musicPlayer;

                currentPlayer.setOnError(() -> {
                    System.err.println(currentPlayer.getError());

                    if (musicPlayer == currentPlayer) {
                        stopMusic();
                    }
                });

                musicPlayer.play();

                // Exits the method once a track successfully starts
                return;

            } catch (IllegalArgumentException | MediaException e) {
                System.err.println(e.getMessage());
                stopMusic();
            }
        }

        // Continues gameplay without music if all tracks fail
        System.err.println("No background music tracks could be loaded.");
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
        if (correctSound != null) {
            correctSound.play();
        }
    }

    // Plays WrongSound when players make an incorrect guess
    public void playWrongSound() {
        if (wrongSound != null) {
            wrongSound.play();
        }
    }
}