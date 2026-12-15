import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;

public class ResultsView {
// Sets up the window that shows result
    public void show(Stage stage, int correct, int incorrect,
                     int lumiEarned, int totalLumi, Runnable onReplay) {


        //
        Label title = new Label("Time's Up!");
        title.getStyleClass().add("title");

        // Displays the number of correct answers
        Label correctResults = new Label(
                "Correct Answers: " + correct
        );

        // Displays the number of incorrect answers
        Label incorrectResults = new Label(
                "Incorrect Answers: " + incorrect
        );

        // Shows the amount of lumi obtained for that round
        Label reward = new Label(
                "Lumi Earned: " + lumiEarned
        );

        // Shows the total lumi earned for that application window (lumi doesn't save after closing)
        Label balance = new Label("Total Lumi: " + totalLumi);

        // Gives player the option to play again or exit the application
        Button playAgain = new Button("Play Again");
        Button exit = new Button("Exit");

        // If clicked, restarts round
        playAgain.setOnAction(event -> onReplay.run());

        // If clicked, closes application
        exit.setOnAction(event -> stage.close());

        // Aranges "Play Again" and "Exit" buttons next to each other
        HBox buttons = new HBox(15);
        buttons.getChildren().addAll(playAgain, exit);
        buttons.setAlignment(Pos.CENTER);

        // Arranges results and lumi vertically
        VBox root = new VBox(20);
        root.getChildren().addAll(
                title,
                correctResults,
                incorrectResults,
                reward,
                balance,
                buttons
        );

        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 1200, 700);

        // Applies styles from game.css
        scene.getStylesheets().add(
                getClass().getResource("/styles/game.css").toExternalForm()
        );
        stage.setScene(scene);
    }
}