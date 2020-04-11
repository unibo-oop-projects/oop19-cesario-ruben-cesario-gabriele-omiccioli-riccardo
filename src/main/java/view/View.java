package view;

import controller.Controller;
import controller.ControllerEvent;
import controller.stagehandler.playerhandler.PlayerHandler;
import model.Stage;
import view.keyboardhandler.KeyEvent;
import view.keyboardhandler.KeyEventImpl;

public class View {

    private static ArenaUIController arenaController;

    private Controller controller;

    private KeyEvent keyEvent;

    // Variable used to activate or deactivate easter eggs
    private static Boolean easterEggs = false;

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

    public static ArenaUIController getArenaUIController() {
        return arenaController;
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
     * 
     * @param event
     */
    public static void receiveEvent(final ControllerEvent event) {
        switch (event) {
        case ACCELERATE:
            break;
        case SHOOT:
            if (easterEggs) {
                Sound.play("pew");
            } else {
                Sound.play("shoot1");
            }
            break;
        case COLLISION:
            if (easterEggs) {
                Sound.play("punch");
            } else {
                Sound.play("collision1");
            }
            break;
        case EXPLOSION:
            Sound.play("explosion3");
            break;
        case NEXT_LEVEL:
            if (easterEggs) {
                Sound.play("yay");
            } else {
                Sound.play("alarmDouble2");
            }
            break;
        default:
            break;
        }
    }

    public static void reset() {
        easterEggs = false;
    }

    public static void setEasterEggs(final Boolean value) {
        easterEggs = value;
    }

    public static void toggleEasterEggs() {
        easterEggs = !easterEggs;
        if (easterEggs) {
            Sound.changeMusic("elevatorMusic");
            Sound.play("yay");
        } else {
            Sound.changeMusic("arenaMusic2");
        }
    } 

    public static Boolean isEasterEggs() {
        return easterEggs;
    }
}
