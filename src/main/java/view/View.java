package view;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import controller.ControllerEvent;
import controller.stagehandler.playerhandler.PlayerHandler;
import model.Stage;
import view.keyboardhandler.KeyEvent;
import view.keyboardhandler.KeyEventImpl;

public class View {

    private final Executor soundManager = Executors.newSingleThreadExecutor();
    private static ArenaUIController arenaController;
    private final KeyEvent keyEvent;

    // Variable used to activate or deactivate easter eggs
    private static Boolean easterEggs = false;

    /**
     * Temporary constructor.
     */
    public View() {
        this.keyEvent = new KeyEventImpl();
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
        keyEvent.setPlayerHandler(playerHandler);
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
    public void receiveEvent(final ControllerEvent event) {
        switch (event) {
        case SHOOT:
            if (easterEggs) {
                soundManager.execute(() -> Sound.play("pew"));
            } else {
                soundManager.execute(() -> Sound.play("shoot1"));
            }
            break;
        case PROJECTILE_EXPLOSION:
            soundManager.execute(() -> Sound.play("collision1"));
            break;
        case EXPLOSION:
            if (easterEggs) {
                soundManager.execute(() -> Sound.play("yay"));
            } else {
                soundManager.execute(() -> Sound.play("explosion3"));
            }
            break;
        case NEXT_LEVEL:
            if (easterEggs) {
                soundManager.execute(() -> Sound.play("yay"));
            } else {
                soundManager.execute(() -> Sound.play("alarmDouble2"));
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
