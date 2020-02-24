package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

/**
 * This class represent the Main class of the JavaFX-based application.
 */
public final class Main extends Application {

    private static Scene scene;

    private static final int SCENE_WIDTH = 1600;
    private static final int SCENE_HEIGHT = 900;

    //private static final double ASPECT_RATIO = 16.0 / 9.0;

    @Override
    public void start(final Stage stage) throws Exception {

        final Pane root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/mainMenu.fxml"));

        scene = new Scene(root, SCENE_WIDTH, SCENE_HEIGHT);

        stage.initStyle(StageStyle.UNDECORATED);
        stage.centerOnScreen();

        //stage.minWidthProperty().bind(stage.heightProperty().multiply(ASPECT_RATIO));
        //stage.maxWidthProperty().bind(stage.heightProperty().multiply(ASPECT_RATIO));

        /*scene.widthProperty().addListener((obs, old, newWidth) -> {
            stage.setHeight(stage.getWidth() * 1 / ASPECT_RATIO);
        });

        scene.heightProperty().addListener((obs, old, newHeight) -> {
            stage.setWidth(stage.getHeight() * ASPECT_RATIO);
        });*/

        /* stage temporarily not resizable */
        stage.setResizable(false);

        // Stage configuration
        stage.setTitle("OverGit");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * @param args unused
     */
    public static void main(final String[] args) {
        Application.launch(Main.class);
    }

    /**
     * @return scene
     */
    public static Scene getScene() {
        return scene;
    }

}
