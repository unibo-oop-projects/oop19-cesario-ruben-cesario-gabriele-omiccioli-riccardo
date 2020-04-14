package view;

import java.io.IOException;

import controller.ControllerEvent;
import controller.stagehandler.playerhandler.PlayerHandler;
import model.Stage;
import view.arena.ArenaUIController;
import view.keyboardhandler.KeyEvent;

/**
 * Connects the controller to the graphical interface.
 */
public interface View {

	/**
     * Returns the ArenaUIController.
     * @return controller
     */
    ArenaUIController getController();

    /**
     * Returns KeyEvent.
     * @return keyEvent
     */
    KeyEvent getKeyEvent();

    /**
     * Sets ArenaUIController.
     * @param controller
     */
    void setArenaController(ArenaUIController controller);

    /**
     * Returns the ArenaUIController.
     * @return arenaController
     */
    ArenaUIController getArenaUIController();

    /**
     * Sets the PlayerHandler.
     * @param playerHandler
     */
    void setPlayerHandler(PlayerHandler playerHandler);

    /**
     * Refresh elements in arena.
     */
    void refreshArena();

    /**
     * Sets the Stage.
     * @param stage
     */
    void setStage(Stage stage);

    /**
     * Receive an Event.
     * @param event
     */
    void receiveEvent(ControllerEvent event);

    /**
     * Exits the arena.
     * @throws IOException
     */
    void exitArenaWindow();

    /**
     * Resets the easter eggs.
     */
    void reset();

    /**
     * Activate or deactivate easter eggs.
     * @param value
     */
    void setEasterEggs(Boolean value);

    /**
     * Toggle easter eggs.
     */
    void toggleEasterEggs();

    /**
     * Returns if the easter eggs are active.
     * @return easterEggs
     */
    Boolean isEasterEggs();

}
