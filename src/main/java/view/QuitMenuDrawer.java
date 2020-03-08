package view;

import utilities.ScreenUtilities;

public final class QuitMenuDrawer {

    // X and Y positions of the quitMenuBackgorundImage in percentage relative to the stage.
    private static final double BACKGROUND_IMAGE_PX = 50;
    private static final double BACKGROUND_IMAGE_PY = 50;

    // X and Y positions of the quitMenuText in percentage relative to the stage.
    private static final double TEXT_PX = 50;
    private static final double TEXT_PY = 35;

    // X and Y positions of the yesButton in percentage relative to the stage.
    private static final double YES_BUTTON_PX = 40;
    private static final double YES_BUTTON_PY = 50;

    // X and Y positions of the noButton in percentage relative to the stage.
    private static final double NO_BUTTON_PX = 60;
    private static final double NO_BUTTON_PY = 50;

    private static QuitMenuUIController controller;

    private QuitMenuDrawer() {

    }

    public static void draw() {
        controller.backgroundTrasform(ScreenUtilities.getCurrentWidth(), ScreenUtilities.getCurrentHeight());

        controller.quitMenuBackgorundImageTransform(ScreenUtilities.getCurrentScaleFactor(), ScreenUtilities.getCurrentScaleFactor(), 
                ScreenUtilities.getPercXPos(BACKGROUND_IMAGE_PX, controller.getBackgorundImage().getFitWidth()), 
                ScreenUtilities.getPercYPos(BACKGROUND_IMAGE_PY, controller.getBackgorundImage().getFitHeight()));

        controller.quitMenuTextTransform(ScreenUtilities.getCurrentScaleFactor(), ScreenUtilities.getCurrentScaleFactor(), 
                ScreenUtilities.getPercXPos(TEXT_PX, controller.getQuitMenuText().getFitWidth()), 
                ScreenUtilities.getPercYPos(TEXT_PY, controller.getQuitMenuText().getFitHeight()));

        controller.yesButtonTransform(ScreenUtilities.getCurrentScaleFactor(), ScreenUtilities.getCurrentScaleFactor(), 
                ScreenUtilities.getPercXPos(YES_BUTTON_PX, controller.getYesButton().getFitWidth()), 
                ScreenUtilities.getPercYPos(YES_BUTTON_PY, controller.getYesButton().getFitHeight()));

        controller.noButtonTransform(ScreenUtilities.getCurrentScaleFactor(), ScreenUtilities.getCurrentScaleFactor(), 
                ScreenUtilities.getPercXPos(NO_BUTTON_PX, controller.getNoButton().getFitWidth()), 
                ScreenUtilities.getPercYPos(NO_BUTTON_PY, controller.getNoButton().getFitHeight()));
    } 

    /**
     * 
     * @param controller
     */
    public static void setController(final QuitMenuUIController controller) {
        QuitMenuDrawer.controller = controller;
    }
}
