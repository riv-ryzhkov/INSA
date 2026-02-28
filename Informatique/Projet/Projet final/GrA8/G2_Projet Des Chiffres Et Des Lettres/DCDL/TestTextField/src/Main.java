import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        TextField textField = new TextField();
        textField.setPrefWidth(200); // Spécifiez une largeur préférée
        textField.setMinWidth(200); // Largeur minimale pour forcer la taille
        textField.setMaxWidth(Double.MAX_VALUE); // Permet un redimensionnement si nécessaire

        VBox root = new VBox(textField);
        Scene scene = new Scene(root, 400, 200); // Taille de la fenêtre

        stage.setTitle("Test TextField");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}