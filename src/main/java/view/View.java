package view;

import java.io.IOException;

import controller.ControllerEvent;
import controller.stagehandler.playerhandler.PlayerHandler;
import model.Stage;
import view.keyboardhandler.KeyEvent;

/**
 * Connects the controller to the graphical interface.
 */
public interface View {

    /**
     * @return controller
     */
    ArenaUIController getController();

    /**
     * @return keyEvent
     */
    KeyEvent getKeyEvent();

    /**
     * @param controller
     */
    void setArenaController(ArenaUIController controller);

    /**
     * @return arenaController
     */
    ArenaUIController getArenaUIController();

    /**
     * @param playerHandler
     */
    void setPlayerHandler(PlayerHandler playerHandler);

    /**
     * Refresh elements in arena.
     */
    void refreshArena();

    /**
     * @param stage
     */
    void setStage(Stage stage);

    /**
     * @param event
     */
    void receiveEvent(ControllerEvent event);

    /**
     * Loads the leaderboard.
     * @throws IOException
     */
    void goToLeaderboard()  throws IOException;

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
