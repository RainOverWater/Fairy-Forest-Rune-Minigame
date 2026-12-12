import javafx.application.Application;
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

    @Override
    public void start(Stage stage) {

        Label title = new Label("Rune Minigame");
        Label instructions = new Label("Would you like to play?");

        Button yesButton = new Button("Yes");
        Button noButton = new Button("No");

        // Button functionality
        yesButton.setOnAction(event -> {
            instructions.setText("Rune game started!");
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

    public static void main(String[] args) {
        launch(args);
    }
}