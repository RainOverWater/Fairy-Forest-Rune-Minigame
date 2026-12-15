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

public class GameView {
    // Rune sizes can be adjusted
    // Target rune is the rune players need to find the match of
    // Option rune are the 5 runes players need to sort through to find the correct match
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
    public GameView(Player player) {
        this.player = player;
    }

    public void showGame(Stage stage) {

        // Initialize the game first
        game = new RuneGame();

        // Gets instructions from Task
        Label instructions = new Label(game.getInstructions());

        // Creates labels that display the number of correct and incorrect answers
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

        // Runes are all PNGs, so they are loaded with ImageView
        // targetRune is the rune players need to find the match of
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
        audio.playTaskMusic();
        startTimer();
    }

    private void nextRound() {

        // Generate a new round
        List<Rune> runeOptions = game.startRound();

        Rune selectedRune = game.getSelectedRune();

        // Update the target rune image
        Image image = new Image(
                getClass().getResourceAsStream(selectedRune.getImagePath())
        );

        targetRune.setImage(image);

        // Remove the previous answer buttons
        optionsBox.getChildren().clear();

        // Generate new answer buttons
        for (Rune rune : runeOptions) {

            Image optionImage = new Image(
                    getClass().getResourceAsStream(rune.getImagePath())
            );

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

        // Add the reward to the player's total lumi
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
