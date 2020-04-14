package view.image;

import application.Main;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.shape.Rectangle;
import view.display.ScreenUtilities;

public final class ViewComponentUtilities {

    private static boolean smoothImages;

    private ViewComponentUtilities() {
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

}
