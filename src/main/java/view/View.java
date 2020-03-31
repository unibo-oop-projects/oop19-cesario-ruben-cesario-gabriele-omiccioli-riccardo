package view;

import controller.stagehandler.playerhandler.PlayerHandler;
import view.keyboardhandler.KeyEvent;
import view.keyboardhandler.KeyEventImpl;

public class View {

    private ArenaUIController controller;

    private KeyEvent keyEvent;

    /**
     * Temporary constructor.
     */
    public View() {
        this.keyEvent = new KeyEventImpl();
    }

    /**
     * @return controller
     */
    public ArenaUIController getController() {
        return this.controller;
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
    public void setController(final ArenaUIController controller) {
        this.controller = controller;
    }

    /**
     * @param playerHandler
     */
    public void setPlayerHandler(final PlayerHandler playerHandler) {
        keyEvent = new KeyEventImpl(playerHandler);
    }

}
