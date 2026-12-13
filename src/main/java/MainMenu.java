import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;

public class MainMenu {

    private final Player player;

    public MainMenu(Player player) {
        this.player = player;
    } // This closing bracket was missing

    public void show(Stage stage) {

        Label title = new Label("Rune Minigame");
        Label instructions = new Label("Would you like to play?");

        Button yesButton = new Button("Yes");
        Button noButton = new Button("No");

        yesButton.setOnAction(event -> {

            GameView gameView = new GameView(player);
            gameView.showGame(stage);

        });

        noButton.setOnAction(event -> {
            stage.close();
        });

        HBox buttons = new HBox(15);
        buttons.getChildren().addAll(yesButton, noButton);
        buttons.setAlignment(Pos.CENTER);

        VBox root = new VBox(20);
        root.getChildren().addAll(title, instructions, buttons);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 800, 600);

        stage.setScene(scene);
    }
}