package controller;

import java.io.IOException;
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
        case W:
            up = true;
            break;
        case DOWN:
        case S:
            down = true;
            break;
        case LEFT:
        case A:
            left = true;
            break;
        case RIGHT:
        case D:
            right = true;
            break;
        case SPACE:
            space = true;
            break;
        case ESCAPE:
            try {
                ((MainMenuUIController) utilities.ui.Loader.loadFXML("layouts/quitMenu.fxml").getController()).draw();
            } catch (IOException e) {
                e.printStackTrace();
            }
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
