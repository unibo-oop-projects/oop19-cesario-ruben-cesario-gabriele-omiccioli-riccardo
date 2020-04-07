package view;

import controller.Controller;
import controller.stagehandler.playerhandler.PlayerHandler;
import model.Stage;
import view.keyboardhandler.KeyEvent;
import view.keyboardhandler.KeyEventImpl;

public class View {

    private static ArenaUIController arenaController;

    private Controller controller;

    private KeyEvent keyEvent;

    private Sound sound = new Sound();

    /**
     * Temporary constructor.
     * @param controller
     */
    public View(final Controller controller) {
        this.keyEvent = new KeyEventImpl();
        this.controller = controller;
    }

    /**
     * @return controller
     */
    public static ArenaUIController getController() {
        return arenaController;
    }

    /**
     * @return keyEvent
     */
    public KeyEvent getKeyEvent() {
        return this.keyEvent;
    }

    /**
     * @param controller
     */
    public static void setArenaController(final ArenaUIController controller) {
        arenaController = controller;
    }

    /**
     * @param playerHandler
     */
    public void setPlayerHandler(final PlayerHandler playerHandler) {
        keyEvent = new KeyEventImpl(playerHandler);
    }

    /**
     * 
     */
    public void refreshArena() {
        arenaController.refresh();
    }

    /**
     * @param stage
     */
    public void setStage(final Stage stage) {
        arenaController.setStage(stage);
    }

    /**
     * @return sound
     */
    public Sound getSound() {
        return this.sound;
    }

}
