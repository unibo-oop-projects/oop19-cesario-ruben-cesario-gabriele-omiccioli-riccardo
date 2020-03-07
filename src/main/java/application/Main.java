package application;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.ImageCursor;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import view.MainMenuUIController;

/**
 * This class represent the Main class of the JavaFX-based application.
 */
public final class Main extends Application {

    private static Scene scene;
    private static Stage stageRef;

    private static MainMenuUIController mainMenuUIController;

    private static controller.KeyEvent keyEvent;

    // Used to store stage position when a mouse button is pressed
    private double stageX, stageY;
    // Used to store mouse position when a mouse button is pressed
    private double mouseX, mouseY;

    @Override
    public void start(final Stage stage) throws Exception {

        // Saving a reference of the stage in the variable stageRef
        setStage(stage);


        FXMLLoader fxmlLoader = new FXMLLoader(ClassLoader.getSystemResource("layouts/mainMenu.fxml"));
        final Pane root = fxmlLoader.load();
        mainMenuUIController = fxmlLoader.getController();

        //final Pane root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/mainMenu.fxml"));

        utilities.ScreenUtilities.initializeScreenSize();
        final double initialWidth = utilities.ScreenUtilities.getCurrentWidth();
        final double initialHeight = utilities.ScreenUtilities.getCurrentHeight();

        scene = new Scene(root, initialWidth, initialHeight);

        // Setting mouse cursor image
        Image image = utilities.ImageLoader.loadImage("resources/images/mousePointer.png");
        scene.setCursor(new ImageCursor(image));

        stage.initStyle(StageStyle.UNDECORATED);
        stage.centerOnScreen();

        // Disabled full screen text and exit full screen with ESC key
        stage.fullScreenExitHintProperty().set("");
        stage.fullScreenExitKeyProperty().set(KeyCombination.NO_MATCH);

        stage.setScene(scene);
        stage.show();
        stage.toFront();

        // When a mouse button is pressed the mouse position and the stage position is saved
        final EventHandler<MouseEvent> mousePressedHandler = event -> {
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
        final EventHandler<MouseEvent> mouseDraggedHandler = event -> {
            // If the stage is in full screen it is not possible to move it by mouse drag
            if (!stage.isFullScreen()) {
                stage.setX(stageX + (event.getScreenX() - mouseX));
                stage.setY(stageY + (event.getScreenY() - mouseY));
            }
        };
        stage.addEventFilter(MouseEvent.MOUSE_DRAGGED, mouseDraggedHandler);

        // Keyboard key pressed handler
        keyEvent = new controller.KeyEvent();
        final EventHandler<KeyEvent> keyPressedHandler = event -> {
            keyEvent.keyAction(event.getCode());
        };
        stage.addEventFilter(KeyEvent.KEY_PRESSED, keyPressedHandler);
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

    public static void setStage(final Stage stage) {
        stageRef = stage;
    }

    public static Stage getStage() {
        return stageRef;
    }

    public static MainMenuUIController getMainMenuUIController() {
        return mainMenuUIController;
    }

    public static controller.KeyEvent getKeyEvent() {
        return keyEvent;
    }
}
