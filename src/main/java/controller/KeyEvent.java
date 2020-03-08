package controller;

import java.io.IOException;
import application.Main;
import javafx.fxml.FXMLLoader;
import javafx.scene.input.KeyCode;
import view.MainMenuUIController;

public class KeyEvent {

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
            utilities.ScreenUtilities.setNextResolution();
            break;
        case COMMA:
            utilities.ScreenUtilities.setPreviousResolution();
            break;
        case ESCAPE:
            //Main.getScene().setRoot(FXMLLoader.load(ClassLoader.getSystemResource("layouts/mainMenu.fxml")));
            FXMLLoader fxmlLoader = new FXMLLoader(ClassLoader.getSystemResource("layouts/mainMenu.fxml"));
            //fxmlLoader.setController(utilities.UIUtilities.getMainMenuUIController());
            utilities.UIUtilities.setMainMenuUIController(fxmlLoader.getController());
            try {
                Main.getScene().setRoot(fxmlLoader.load());
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            //utilities.UIUtilities.getMainMenuUIController().draw();
            ((MainMenuUIController) fxmlLoader.getController()).draw();
            break;
        case UP:

            break;
        case DOWN:

            break;
        case LEFT:

            break;
        case RIGHT:

            break;
        case END:
            System.exit(0);
            break;
        default:
            break;
        }

    }

}
