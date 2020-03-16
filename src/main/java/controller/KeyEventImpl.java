package controller;

import java.io.IOException;
import application.Main;
import javafx.fxml.FXMLLoader;
import javafx.scene.input.KeyCode;
import view.MainMenuUIController;

/**
 * @see KeyEvent
 */
public class KeyEventImpl implements KeyEvent {

    private static boolean up;
    private static boolean down;
    private static boolean left;
    private static boolean right;
    private static boolean space;

    /**
     * {@inheritDoc}
     */
    @Override
    public void keyPressed(final KeyCode key) {
        switch (key) {
        case UP:
            up = true;
            break;
        case DOWN:
            down = true;
            break;
        case LEFT:
            left = true;
            break;
        case RIGHT:
            right = true;
            break;
        case SPACE:
            space = true;
            break;
        case ESCAPE:
            //Main.getScene().setRoot(FXMLLoader.load(ClassLoader.getSystemResource("layouts/mainMenu.fxml")));
            final FXMLLoader fxmlLoader = new FXMLLoader(ClassLoader.getSystemResource("layouts/mainMenu.fxml"));
            //fxmlLoader.setController(utilities.UIUtilities.getMainMenuUIController());
            utilities.ui.UIUtilities.setMainMenuUIController(fxmlLoader.getController());
            try {
                Main.getScene().setRoot(fxmlLoader.load());
            } catch (IOException e) {
                e.printStackTrace();
            }
            //utilities.UIUtilities.getMainMenuUIController().draw();
            ((MainMenuUIController) fxmlLoader.getController()).draw();
            break;
        case END:
            System.exit(0);
            break;
        default:
            break;
        }
     }

    /**
     * {@inheritDoc}
     */
    @Override
    public void keyReleased(final KeyCode key) {
        switch (key) {
        case UP:
            up = false;
            break;
        case DOWN:
            down = false;
            break;
        case LEFT:
            left = false;
            break;
        case RIGHT:
            right = false;
            break;
        case SPACE:
            space = false;
            break;
        default:
            break;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final boolean isUpPressed() {
       return up;
   }

    /**
     * {@inheritDoc}
     */
    @Override
    public final boolean isDownPressed() {
       return down;
   }

    /**
     * {@inheritDoc}
     */
    @Override
    public final boolean isLeftPressed() {
       return left;
   }

    /**
     * {@inheritDoc}
     */
    @Override
    public final boolean isRightPressed() {
        return right;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final boolean isSpacePressed() {
        return space;
    }

}
