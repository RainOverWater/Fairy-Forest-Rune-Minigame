import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;

// Creates and displays the main menu UI
public class MainMenu {

    private final Player player;

    // Gets player which has total lumi earned (from this session)
    public MainMenu(Player player) {
        this.player = player;
    }

    // Main menu creation
    public void show(Stage stage) {

        Label title = new Label("Rune Match");

        // Styles are set in game.css for easy and consistent UI
        // Sets style
        title.getStyleClass().add("title");
        Label instructions = new Label("Would you like to play?");

        Button yesButton = new Button("Yes");
        Button noButton = new Button("No");

        // If player selects yes, this starts the game
        yesButton.setOnAction(event -> {

            GameView gameView = new GameView(player);
            gameView.showGame(stage);

        });
   // If player selects no, this closes the application window

        noButton.setOnAction(event -> {
            stage.close();
        });

        // Yes and No buttons arranged horizontally, 15 pixels between
        HBox buttons = new HBox(15);
        buttons.getChildren().addAll(yesButton, noButton);
        buttons.setAlignment(Pos.CENTER);

        // Title, instructions, and yes/no buttons arranged vertically to each other, 20 pixels between
        VBox root = new VBox(20);
        root.getChildren().addAll(title, instructions, buttons);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 1200, 700);

        // Loads style from game.css
        scene.getStylesheets().add(
                getClass().getResource("/styles/game.css").toExternalForm()
        );

        // This scene is set to the app window
        stage.setScene(scene);
    }
}