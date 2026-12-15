import java.util.List;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;
import java.io.InputStream;
import java.io.IOException;
import javafx.scene.control.Alert;
import java.util.Map;
import java.util.HashMap;

public class GameView {
    // Rune sizes can be adjusted
    // Target rune is the rune players need to find the match of
    // Option runes are the 5 runes players need to sort through to find the correct match
    private static final int TARGET_RUNE_SIZE = 275;
    private static final int OPTION_RUNE_SIZE = 200;

    private RuneGame game;
    private ImageView targetRune;
    private HBox optionsBox;
    private Label feedback;
    private Label correctLabel;
    private Label incorrectLabel;
    private Label timerLabel;
    private Timer timer;
    private final Player player;
    private final AudioManager audio = new AudioManager();

    // Stores previously loaded rune images to avoid repeated loading
    private final Map<String, Image> imageCache = new HashMap<>();

    public GameView(Player player) {
        this.player = player;
    }

    public void showGame(Stage stage) {

        // Initialize the game first
        game = new RuneGame();

        // Gets instructions from Task
        Label instructions = new Label(game.getInstructions());

        // Creates labels that display feedback and answer counts
        feedback = new Label("");
        correctLabel = new Label("Correct: 0");
        incorrectLabel = new Label("Incorrect: 0");

        // Initialize the timer using the game's duration
        timer = new Timer(game.getRoundTime());
        timerLabel = new Label("Time: " + timer.getTimeRemaining());
        timerLabel.getStyleClass().add("timer");

        HBox scoreBox = new HBox(30);
        scoreBox.getChildren().addAll(correctLabel, incorrectLabel);
        scoreBox.setAlignment(Pos.CENTER);

        // Displays the target rune that players need to match
        targetRune = new ImageView();

        // TARGET_RUNE_SIZE can be adjusted
        targetRune.setFitWidth(TARGET_RUNE_SIZE);
        targetRune.setPreserveRatio(true);

        optionsBox = new HBox(15);
        optionsBox.setAlignment(Pos.CENTER);

        VBox root = new VBox(20);

        // Gets all the UI elements needed to play the game
        root.getChildren().addAll(
                timerLabel,
                scoreBox,
                instructions,
                targetRune,
                optionsBox,
                feedback
        );

        root.setAlignment(Pos.CENTER);

        Scene gameScene = new Scene(root, 1200, 700);
        gameScene.getStylesheets().add(
                getClass().getResource("/styles/game.css").toExternalForm()
        );

        stage.setScene(gameScene);

        nextRound();

        // Only starts the music and timer if the images loaded successfully
        if (!optionsBox.isDisable()) {
            audio.playTaskMusic();
            startTimer();
        }
    }

    // Loads a rune image and handles missing or invalid image files
// Loads and caches rune images to avoid repeatedly loading files
    private Image loadImage(String path) {

        // Returns the existing image if it has already been loaded
        if (imageCache.containsKey(path)) {
            return imageCache.get(path);
        }

        try (InputStream stream = getClass().getResourceAsStream(path)) {

            // Verifies that the image file exists
            if (stream == null) {
                throw new IOException("Image not found: " + path);
            }

            Image image = new Image(stream);

            // Checks whether the image loaded successfully
            if (image.isError()) {
                throw new IOException("Unable to load image: " + path);
            }

            // Stores the successfully loaded image for future use
            imageCache.put(path, image);

            return image;

        } catch (IOException e) {
            System.err.println(e.getMessage());
            return null;
        }
    }

    private void nextRound() {

        // Generate a new round
        List<Rune> runeOptions = game.startRound();

        Rune selectedRune = game.getSelectedRune();

        // Load the target rune image
        Image image = loadImage(selectedRune.getImagePath());

        // Prevents gameplay if the target image failed to load
        if (image == null) {
            handleImageError();
            return;
        }

        targetRune.setImage(image);

        // Remove the previous answer buttons
        optionsBox.getChildren().clear();

        // Generate new answer buttons
        for (Rune rune : runeOptions) {

            Image optionImage = loadImage(rune.getImagePath());

            // Prevents gameplay if an option image failed to load
            if (optionImage == null) {
                handleImageError();
                return;
            }

            ImageView optionView = new ImageView(optionImage);
            optionView.setFitWidth(OPTION_RUNE_SIZE);
            optionView.setPreserveRatio(true);

            Button runeButton = new Button();
            runeButton.setGraphic(optionView);
            runeButton.setFocusTraversable(false);
            runeButton.getStyleClass().add("rune-button");

            runeButton.setOnAction(event -> {

                if (game.checkRune(rune)) {
                    feedback.setText("Correct!");
                    audio.playCorrectSound();
                } else {
                    feedback.setText("Incorrect!");
                    audio.playWrongSound();
                }

                correctLabel.setText("Correct: " + game.getCorrectAnswers());
                incorrectLabel.setText("Incorrect: " + game.getIncorrectAnswers());

                nextRound();
            });

            optionsBox.getChildren().add(runeButton);
        }
    }

    // Displays an error and prevents gameplay with missing images
    private void handleImageError() {
        timer.stop();
        audio.stopMusic();
        optionsBox.setDisable(true);

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Image Error");
        alert.setHeaderText("Unable to load rune images.");
        alert.setContentText("Please check the game resource files.");
        alert.showAndWait();
    }

    private void startTimer() {

        timer.start(
                remaining -> timerLabel.setText("Time: " + remaining),
                () -> endGame()
        );
    }

    private void endGame() {
        audio.stopMusic();
        optionsBox.setDisable(true);

        int correct = game.getCorrectAnswers();
        int incorrect = game.getIncorrectAnswers();

        RewardCalculator calculator = new RewardCalculator();

        int lumiEarned = calculator.calculateReward(
                correct, incorrect
        );

        // Add the reward to the player's total Lumi
        player.addLumi(lumiEarned);

        Stage stage = (Stage) optionsBox.getScene().getWindow();

        ResultsView results = new ResultsView();

        results.show(
                stage,
                correct,
                incorrect,
                lumiEarned,
                player.getLumi(),
                () -> showGame(stage)
        );
    }
}