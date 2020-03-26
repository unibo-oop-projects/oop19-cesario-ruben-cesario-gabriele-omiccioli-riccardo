package utilities.ui;

import application.Main;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.shape.Rectangle;
import view.ArenaUIController;
import view.LeaderboardUIController;
import view.MainMenuUIController;
import view.OptionsMenuUIController;
import view.QuitMenuUIController;

public final class UIUtilities {

    private static boolean smoothImages;

    private static MainMenuUIController mainMenuUIController;
    private static ArenaUIController arenaUIController;
    private static LeaderboardUIController leaderboardUIController;
    private static OptionsMenuUIController optionsMenuUIController;
    private static QuitMenuUIController quitMenuUIController;

    private UIUtilities() {
    }

    public static <E extends Region> void resizeAndReposition(final E node, final double x, final double y) {
        node.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        node.setScaleY(ScreenUtilities.getCurrentScaleFactor());
        node.setLayoutX(ScreenUtilities.getPercXPos(x, node.getPrefWidth()));
        node.setLayoutY(ScreenUtilities.getPercYPos(y, node.getPrefHeight()));
    }

    public static void resizeAndReposition(final ImageView image, final double x, final double y) {
        image.setSmooth(smoothImages);
        image.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        image.setScaleY(ScreenUtilities.getCurrentScaleFactor());
        image.setLayoutX(ScreenUtilities.getPercXPos(x, image));
        image.setLayoutY(ScreenUtilities.getPercYPos(y, image));
    }

    public static void resizeAndReposition(final Pane panel, final Rectangle background) {
        if (Main.getStage().isFullScreen()) {
            panel.setStyle("-fx-background-color: #000000");
            panel.setLayoutX((ScreenUtilities.getScreenWidth() - ScreenUtilities.getCurrentWidth()) / 2);
            panel.setLayoutY((ScreenUtilities.getScreenHeight() - ScreenUtilities.getCurrentHeight()) / 2);
        } else {
            panel.setLayoutX(0);
            panel.setLayoutY(0);
        }
        background.setWidth(ScreenUtilities.getCurrentWidth());
        background.setHeight(ScreenUtilities.getCurrentHeight());
    }

    /*public static void resizeAndReposition(final Label label, final double x, final double y) {
        label.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        label.setScaleY(ScreenUtilities.getCurrentScaleFactor());
        label.setLayoutX(ScreenUtilities.getPercXPos(x, label.getPrefWidth()));
        label.setLayoutY(ScreenUtilities.getPercYPos(y, label.getPrefHeight()));
    }*/

    public static <E extends Region> void resize(final E node) {
        node.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        node.setScaleY(ScreenUtilities.getCurrentScaleFactor());
    }

    public static void resize(final ImageView image) {
        image.setSmooth(smoothImages);
        image.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        image.setScaleY(ScreenUtilities.getCurrentScaleFactor());
    }

    public static <E extends Region> void reposition(final E node, final double x, final double y) {
        node.setLayoutX(ScreenUtilities.getPercXPos(x, node.getPrefWidth()));
        node.setLayoutY(ScreenUtilities.getPercYPos(y, node.getPrefHeight()));
    }

    public static void reposition(final ImageView image, final double x, final double y) {
        image.setLayoutX(ScreenUtilities.getPercXPos(x, image));
        image.setLayoutY(ScreenUtilities.getPercYPos(y, image));
    }

    public static void setSmooth(final boolean value) {
        smoothImages = value;
    }

    public static boolean isSmooth() {
        return smoothImages;
    }

    public static MainMenuUIController getMainMenuUIController() {
        return mainMenuUIController;
    }

    public static ArenaUIController getArenaUIController() {
        return arenaUIController;
    }

    public static LeaderboardUIController getLeaderboardUIController() {
        return leaderboardUIController;
    }

    public static OptionsMenuUIController getOptionsMenuUIController() {
        return optionsMenuUIController;
    }

    public static QuitMenuUIController getQuitMenuUIController() {
        return quitMenuUIController;
    }

    public static void setMainMenuUIController(final MainMenuUIController mainMenuUIController) {
        UIUtilities.mainMenuUIController = mainMenuUIController;
    }

    public static void setArenaUIController(final ArenaUIController arenaUIController) {
        UIUtilities.arenaUIController = arenaUIController;
    }

    public static void setLeaderboardUIController(final LeaderboardUIController leaderboardUIController) {
        UIUtilities.leaderboardUIController = leaderboardUIController;
    }

    public static void setOptionsMenuUIController(final OptionsMenuUIController optionsMenuUIController) {
        UIUtilities.optionsMenuUIController = optionsMenuUIController;
    }

    public static void setQuitMenuUIController(final QuitMenuUIController quitMenuUIController) {
        UIUtilities.quitMenuUIController = quitMenuUIController;
    }

}
