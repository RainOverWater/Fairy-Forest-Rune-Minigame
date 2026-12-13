import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Player player = new Player();

        stage.setTitle("Rune Minigame");

        MainMenu menu = new MainMenu(player);
        menu.show(stage);

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}