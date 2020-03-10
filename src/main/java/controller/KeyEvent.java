package controller;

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
     * @return The state of the UP key.
     */
    boolean isUpPressed();

    /**
     * @return The state of the DOWN key.
     */
    boolean isDownPressed();

    /**
     * @return The state of the LEFT key.
     */
    boolean isLeftPressed();

    /**
     * @return The state of the RIGHT key.
     */
    boolean isRightPressed();

    /**
     * @return The state of the SPACE key.
     */
    boolean isSpacePressed();

}
