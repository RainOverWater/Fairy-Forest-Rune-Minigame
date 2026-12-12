import javafx.application.Application;

import java.util.List;

import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;

import java.util.Objects;

public class Main extends Application {
    private RuneGame game;
    private ImageView targetRune;
    private HBox optionsBox;
    private Label feedback;
    @Override
    public void start(Stage stage) {

        Label title = new Label("Rune Minigame");
        Label instructions = new Label("Would you like to play?");

        Button yesButton = new Button("Yes");
        Button noButton = new Button("No");

        // Button functionality
        yesButton.setOnAction(event -> {
            showGame(stage);
        });

        noButton.setOnAction(event -> {
            stage.close();
        });

        // Organize the buttons horizontally
        HBox buttons = new HBox(15);
        buttons.getChildren().addAll(yesButton, noButton);
        buttons.setAlignment(Pos.CENTER);

        // Organize everything vertically
        VBox root = new VBox(20);
        root.getChildren().addAll(title, instructions, buttons);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 800, 600);

        stage.setTitle("Rune Minigame");
        stage.setScene(scene);
        stage.show();
    }

    private void showGame(Stage stage) {

        Label instructions = new Label("Select the matching rune!");
        feedback = new Label("");

        game = new RuneGame();

        targetRune = new ImageView();
        targetRune.setFitWidth(150);
        targetRune.setPreserveRatio(true);

        optionsBox = new HBox(15);
        optionsBox.setAlignment(Pos.CENTER);

        VBox root = new VBox(20);
        root.getChildren().addAll(instructions, targetRune, optionsBox, feedback);
        root.setAlignment(Pos.CENTER);

        Scene gameScene = new Scene(root, 800, 600);
        stage.setScene(gameScene);

        nextRound();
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
            optionView.setFitWidth(80);
            optionView.setPreserveRatio(true);

            Button runeButton = new Button();
            runeButton.setGraphic(optionView);

            runeButton.setOnAction(event -> {

                if (game.checkRune(rune)) {
                    feedback.setText("Correct!");
                } else {
                    feedback.setText("Incorrect!");
                }

                nextRound();
            });

            optionsBox.getChildren().add(runeButton);
        }
    }
        public static void main (String[]args){
            launch(args);
        }
    }