package controller;

import java.io.IOException;

import application.Main;
import javafx.fxml.FXMLLoader;
import javafx.scene.input.KeyCode;



public final class KeyEvent {

    private static final double ASPECT_RATIO = 16.0 / 9.0;

    private KeyEvent() {

    }

    public static void keyAction(final KeyCode key) {
        System.out.println(key);

        if (key.compareTo(KeyCode.PERIOD) == 0) {
            Main.getStage().setHeight(Main.getStage().getHeight() + 10);
            Main.getStage().setWidth(Main.getStage().getHeight() * ASPECT_RATIO);
        } else if (key.compareTo(KeyCode.COMMA) == 0) {
            Main.getStage().setHeight(Main.getStage().getHeight() - 10);
            Main.getStage().setWidth(Main.getStage().getHeight() * ASPECT_RATIO);

        } else if (key.compareTo(KeyCode.ESCAPE) == 0) {
            try {
                Main.getScene().setRoot(FXMLLoader.load(ClassLoader.getSystemResource("layouts/mainMenu.fxml")));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    }
}
