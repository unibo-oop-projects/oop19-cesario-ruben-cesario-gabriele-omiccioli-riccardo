package controller;

import java.io.IOException;
import application.Main;
import javafx.fxml.FXMLLoader;
import javafx.scene.input.KeyCode;
import view.ArenaUIController;

public class KeyEvent {

    private ArenaUIController arenaUIController;

    private static final double ASPECT_RATIO = 16.0 / 9.0;

    public KeyEvent() {

    }
    /**
     * 
     * @param key
     * @return 
     */
    public void keyAction(final KeyCode key) {
        System.out.println(key);

        switch (key) {
        case PERIOD:
            Main.getStage().setHeight(Main.getStage().getHeight() + 10);
            Main.getStage().setWidth(Main.getStage().getHeight() * ASPECT_RATIO);
            break;
        case COMMA:
            Main.getStage().setHeight(Main.getStage().getHeight() - 10);
            Main.getStage().setWidth(Main.getStage().getHeight() * ASPECT_RATIO);
            break;
        case ESCAPE:
            try {
                Main.getScene().setRoot(FXMLLoader.load(ClassLoader.getSystemResource("layouts/mainMenu.fxml")));
            } catch (IOException e) {
                e.printStackTrace();
            }
            break;
        case UP:
            arenaUIController.moveUp();
            break;
        case DOWN:
            arenaUIController.moveDown();
            break;
        case LEFT:
            arenaUIController.moveLeft();
            break;
        case RIGHT:
            arenaUIController.moveRight();
            break;
        case END:
            System.exit(0);
            break;
        default:
            break;
        }

    }

    public final void setArenaUIController(final ArenaUIController a) {
        this.arenaUIController = a;
    }
}
