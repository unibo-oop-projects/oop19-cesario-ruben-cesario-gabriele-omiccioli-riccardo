package view;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.regex.Pattern;

import application.Main;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import model.entity.EntityID;
import utilities.ui.Loader;
import utilities.ui.UIUtilities;

public final class SpaceshipSelectionUIController implements Initializable {

    // X and Y positions of selection items in percentage relative to the stage.
    private static final double BACKGROUND_X = 50;
    private static final double BACKGROUND_Y = 50;
    // X and Y positions of the backButton image in percentage relative to the stage.
    private static final double BACK_X = 4;
    private static final double BACK_Y = 7;
    // X and Y positions of the first selectable spaceship in percentage relative to the stage.
    private static final double SELECTION_ONE_X = 35;
    private static final double SELECTION_ONE_Y = 49;
    // X and Y positions of the second selectable spaceship in percentage relative to the stage.
    private static final double SELECTION_TWO_X = 50;
    private static final double SELECTION_TWO_Y = 49;
    // X and Y positions of the third selectable spaceship in percentage relative to the stage.
    private static final double SELECTION_THREE_X = 65;
    private static final double SELECTION_THREE_Y = 49;
    // X and Y positions of the start game item in percentage relative to the stage.
    private static final double START_GAME_X = 50;
    private static final double START_GAME_Y = 65;
    // X and Y positions of the player name panel in percentage relative to the stage.
    private static final double NAME_PANEL_X = 50;
    private static final double NAME_PANEL_Y = 35;
    @FXML 
    private Pane panel;
    @FXML 
    private Rectangle background;
    @FXML
    private ImageView back;
    @FXML
    private ImageView backgroundImage;
    @FXML
    private ImageView firstSelectionItem;
    @FXML
    private ImageView secondSelectionItem;
    @FXML
    private ImageView thirdSelectionItem;
    @FXML
    private ImageView startGame;
    @FXML
    private TextField playerNamePanel;

    private static final Pattern USERNAME_REGEX = Pattern.compile("[a-zA-Z]{3,10}");
    private static final String ERROR_REGEX = "Please insert a valid name";
    private static final String ERROR_NOT_SELECTED_SPACESHIP = "You must select your spaceship first";

    private final Map<EntityID, Boolean> keys = new HashMap<>();

    /**
     * Initialize the controller after its root element has been completely processed.
     */
    @Override
    public void initialize(final URL location, final ResourceBundle resources) {
        this.keys.put(EntityID.SPACESHIP_BASIC, false);
        this.keys.put(EntityID.SPACESHIP_BASIC, false);
        this.keys.put(EntityID.SPACESHIP_BASIC, false);
        this.playerNamePanel.setFocusTraversable(false);
    }

    /**
     * Return to the main menu.
     * @throws IOException - if an error occurs during loading
     */
    @FXML
    private void backtoMainMenu() throws IOException {
        ((MainMenuUIController) Loader.loadFXML("layouts/mainMenu.fxml").getController()).draw();
    }

    /**
     * Select the first shapeship to use in the game.
     */
    @FXML
    private void selectFirst() {
        this.keys.replaceAll((entity, selected) -> entity.equals(EntityID.SPACESHIP_BASIC) ? true : false);
    }

    /**
     * Select the second shapeship to use in the game.
     */
    @FXML
    private void selectSecond() {
        this.keys.replaceAll((entity, selected) -> entity.equals(EntityID.SPACESHIP_BASIC) ? true : false);
    }

    /**
     * Select the third shapeship to use in the game.
     */
    @FXML
    private void selectThird() {
        this.keys.replaceAll((entity, selected) -> entity.equals(EntityID.SPACESHIP_BASIC) ? true : false);
    }

    /**
     * Starts the game if the user types a valid name and has
     * selected one of the listed spaceship.
     * @throws IOException - if an error occurs during loading
     */
    @FXML
    private void startGame() throws IOException {
        if (checkPlayerName(this.playerNamePanel.getText().toString())) {
            final Optional<EntityID> selected = getSelected();
            if (!selected.equals(Optional.empty())) {
                ((ArenaUIController) Loader.loadFXML("layouts/arena.fxml").getController()).initialize();
                Main.getController().startStageGame(this.playerNamePanel.getText(), selected.get());
                Sound.changeMusic("arenaMusic1");
                System.out.println("NAME: " + this.playerNamePanel.getText() + "SHIP: " + selected.get());
            } else {
                this.playerNamePanel.setText(ERROR_NOT_SELECTED_SPACESHIP);
            }
        } else {
            this.playerNamePanel.setText(ERROR_REGEX);
        }
    }

    /**
     * Check if the user has typed a valid name based on a regex.
     * @param name
     * @return if the user has typed a valid name
     */
    private boolean checkPlayerName(final String name) {
        System.out.println("NAME: " + name);
        return USERNAME_REGEX.asMatchPredicate().test(name);

    }

    /**
     * Return the selected spaceship by the user.
     * @return an Optional contains the selected spaceship. If the user
     * hasn't select any spaceship, Optional.empty() is returned.
     */
    private Optional<EntityID> getSelected() {
        return this.keys.entrySet().stream().filter(ship -> ship.getValue()).map(ship -> ship.getKey()).findFirst();
    }

    /**
     * Resizes and reposition all elements after the related FXML
     * file is loaded to adapt them to the resolution of the game.
     */
    public void draw() {
        UIUtilities.resizeAndReposition(this.panel, this.background);
        UIUtilities.resizeAndReposition(this.backgroundImage, BACKGROUND_X, BACKGROUND_Y);
        UIUtilities.resizeAndReposition(this.back, BACK_X, BACK_Y);
        UIUtilities.resizeAndReposition(this.firstSelectionItem, SELECTION_ONE_X, SELECTION_ONE_Y);
        UIUtilities.resizeAndReposition(this.secondSelectionItem, SELECTION_TWO_X, SELECTION_TWO_Y);
        UIUtilities.resizeAndReposition(this.thirdSelectionItem, SELECTION_THREE_X, SELECTION_THREE_Y);
        UIUtilities.resizeAndReposition(this.startGame, START_GAME_X, START_GAME_Y);
        UIUtilities.resizeAndReposition(this.playerNamePanel, NAME_PANEL_X, NAME_PANEL_Y);
    }

}
