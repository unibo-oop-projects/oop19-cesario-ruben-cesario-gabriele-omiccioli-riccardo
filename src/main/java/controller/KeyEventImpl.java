package controller;

import java.io.IOException;
import javafx.scene.input.KeyCode;
import view.MainMenuUIController;
import controller.stagehandler.playerhandler.PlayerHandler;

/**
 * @see KeyEvent
 */
public class KeyEventImpl implements KeyEvent {

    private static boolean up;
    private static boolean down;
    private static boolean left;
    private static boolean right;
    private static boolean space;

    private PlayerHandler handler;

    public KeyEventImpl(final PlayerHandler handler) {
        this.handler = handler;
    }

    public KeyEventImpl() {
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void keyPressed(final KeyCode key) {
        switch (key) {
        case UP:
        case W:
            handler.activate(PlayerHandler.PlayerAction.ACCELERATE);
            break;
        case DOWN:
        case S:
            handler.activate(PlayerHandler.PlayerAction.DECELERATE);
            break;
        case LEFT:
        case A:
            handler.activate(PlayerHandler.PlayerAction.ROTATE_ANTICLOCKWISE);
            break;
        case RIGHT:
        case D:
            handler.activate(PlayerHandler.PlayerAction.ROTATE_CLOCKWISE);
            break;
        case SPACE:
            handler.activate(PlayerHandler.PlayerAction.SHOOT);
            break;
        case ESCAPE:
            try {
                ((MainMenuUIController) utilities.ui.Loader.loadFXML("layouts/mainMenu.fxml").getController()).draw();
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
        case W:
            handler.deactivate(PlayerHandler.PlayerAction.ACCELERATE);
            break;
        case DOWN:
        case S:
            handler.deactivate(PlayerHandler.PlayerAction.DECELERATE);
            break;
        case LEFT:
        case A:
            handler.deactivate(PlayerHandler.PlayerAction.ROTATE_ANTICLOCKWISE);
            break;
        case RIGHT:
        case D:
            handler.deactivate(PlayerHandler.PlayerAction.ROTATE_CLOCKWISE);
            break;
        case SPACE:
            handler.deactivate(PlayerHandler.PlayerAction.SHOOT);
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
