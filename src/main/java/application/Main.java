package application;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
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

    // Used to store stage position when a mouse button is pressed
    private double stageX, stageY;
    // Used to store mouse position when a mouse button is pressed
    private double mouseX, mouseY;

    //private static final double ASPECT_RATIO = 16.0 / 9.0;

    @Override
    public void start(final Stage stage) throws Exception {

        final Pane root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/mainMenu.fxml"));

        scene = new Scene(root, SCENE_WIDTH, SCENE_HEIGHT);

        stage.initStyle(StageStyle.UNDECORATED);
        stage.centerOnScreen();

        /* stage temporarily not resizable */
        stage.setResizable(false);

        //stage.minWidthProperty().bind(stage.heightProperty().multiply(ASPECT_RATIO));
        //stage.maxWidthProperty().bind(stage.heightProperty().multiply(ASPECT_RATIO));

        /*scene.widthProperty().addListener((obs, old, newWidth) -> {
            stage.setHeight(stage.getWidth() * 1 / ASPECT_RATIO);
        });

        scene.heightProperty().addListener((obs, old, newHeight) -> {
            stage.setWidth(stage.getHeight() * ASPECT_RATIO);
        });*/

        stage.setScene(scene);
        stage.show();

        // When a mouse button is pressed the mouse position and the stage position is saved
        EventHandler<MouseEvent> mousePressedHandler = event -> {
            mouseX = event.getScreenX();
            mouseY = event.getScreenY();
            stageX = stage.getX();
            stageY = stage.getY();
        };
        stage.addEventFilter(MouseEvent.MOUSE_PRESSED, mousePressedHandler);

        /* The new position of the stage is set starting from the initial position of 
         * the stage and adding the current distance of the mouse from the position of the mouse 
         * at the instant that the mouse button was pressed
         */
        EventHandler<MouseEvent> mouseDraggedHandler = event -> {
            stage.setX(stageX + (event.getScreenX() - mouseX));
            stage.setY(stageY + (event.getScreenY() - mouseY));
        };
        stage.addEventFilter(MouseEvent.MOUSE_DRAGGED, mouseDraggedHandler);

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
