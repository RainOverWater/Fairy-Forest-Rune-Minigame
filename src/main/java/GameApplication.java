import javafx.application.Application;
import javafx.stage.Stage;

// Launches UI
public class GameApplication extends Application {

    @Override
    public void start(Stage stage) {
        Player player = new Player();

        // Sets the title of the window
        stage.setTitle("Rune Minigame");

        // MainMenu gives choice between starting game or no, which exits the application
        MainMenu menu = new MainMenu(player);
        menu.show(stage);

        // Makes window visible
        stage.show();
    }
}