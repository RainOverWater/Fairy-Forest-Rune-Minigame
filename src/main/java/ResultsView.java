import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;

public class ResultsView {

    public void show(Stage stage, int correct, int incorrect,
                     int lumiEarned, int totalLumi, Runnable onReplay) {

        Label title = new Label("Time's Up!");

        Label correctResults = new Label(
                "Correct Answers: " + correct
        );

        Label incorrectResults = new Label(
                "Incorrect Answers: " + incorrect
        );

        Label reward = new Label(
                "Lumi Earned: " + lumiEarned
        );
        Label balance = new Label("Total Lumi: " + totalLumi);

        Button playAgain = new Button("Play Again");
        Button exit = new Button("Exit");

        playAgain.setOnAction(event -> onReplay.run());

        exit.setOnAction(event -> stage.close());

        HBox buttons = new HBox(15);
        buttons.getChildren().addAll(playAgain, exit);
        buttons.setAlignment(Pos.CENTER);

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

        Scene scene = new Scene(root, 800, 600);
        stage.setScene(scene);
    }
}