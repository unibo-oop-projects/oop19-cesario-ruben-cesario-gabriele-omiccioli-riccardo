package view.keyboardhandler;

import controller.stagehandler.playerhandler.PlayerHandler;
import javafx.scene.input.KeyCode;

/**
 * Necessary to memorize and set the state of the pressed keys in order to make possible a "virtual" n-key rollover.
 */
public interface KeyEvent {

    /**
     * Sets the state of a key to pressed.
     * @param key
     */
    void keyPressed(KeyCode key);

    /**
     * Sets the state of a key to not pressed.
     * @param key
     */
    void keyReleased(KeyCode key);


    /**
     * Sets the playerhandler for player-related key events.
     * @param handler
     */
    void setPlayerHandler(PlayerHandler handler);
}
