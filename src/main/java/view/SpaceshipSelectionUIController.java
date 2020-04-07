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
import javafx.util.Pair;
import model.entity.EntityID;
import utilities.ui.UIUtilities;

public final class SpaceshipSelectionUIController implements Initializable {

    // X and Y positions of selection items in percentage relative to the stage.
    private static final double BACKGROUND_X = 50;
    private static final double BACKGROUND_Y = 50;
    // X and Y positions of the first selectable spaceship in percentage relative to the stage.
    private static final double SELECTION_ONE_X = 35;
    private static final double SELECTION_ONE_Y = 50;
    // X and Y positions of the second selectable spaceship in percentage relative to the stage.
    private static final double SELECTION_TWO_X = 50;
    private static final double SELECTION_TWO_Y = 50;
    // X and Y positions of the third selectable spaceship in percentage relative to the stage.
    private static final double SELECTION_THREE_X = 65;
    private static final double SELECTION_THREE_Y = 50;
    // X and Y positions of the start game item in percentage relative to the stage.
    private static final double START_GAME_X = 50;
    private static final double START_GAME_Y = 65;
    // X and Y positions of the player name panel in percentage relative to the stage.
    private static final double NAME_PANEL_X = 50;
    private static final double NAME_PANEL_Y = 35;
    @FXML private Pane panel;
    @FXML private Rectangle background;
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
    private static final String ERROR_REGEX = "Not a valid name";
    private static final String ERROR_NOT_SELECTED_SPACESHIP = "You must select your spaceship first";

    private final Map<Pair<EntityID, String>, Boolean> keys = new HashMap<>();
    private static final String FIRST_SHIP = "image/spaceships/player_spaceship_1.png";
    private static final String SECOND_SHIP = "image/spaceships/player_spaceship_1.png";
    private static final String THIRD_SHIP = "image/spaceships/player_spaceship_1.png";

    @Override
    public void initialize(final URL location, final ResourceBundle resources) {
        this.keys.put(new Pair<EntityID, String>(EntityID.SPACESHIP_BASIC, FIRST_SHIP), false);
        this.keys.put(new Pair<EntityID, String>(EntityID.SPACESHIP_BASIC, SECOND_SHIP), false);
        this.keys.put(new Pair<EntityID, String>(EntityID.SPACESHIP_BASIC, THIRD_SHIP), false);
    }

    @FXML
    public void selectFirst() {
        this.keys.replaceAll((entity, selected) -> entity.getValue().equals(FIRST_SHIP) ? true : false);
    }

    @FXML
    public void selectSecond() {
        this.keys.replaceAll((entity, selected) -> entity.getValue().equals(SECOND_SHIP) ? true : false);
    }

    @FXML
    public void selectThird() {
        this.keys.replaceAll((entity, selected) -> entity.getValue().equals(THIRD_SHIP) ? true : false);
    }

    @FXML
    public void startGame() throws IOException {
        if (checkPlayerName(this.playerNamePanel.getText().toString())) {
            Optional<Pair<EntityID, String>> selected = getSelected();
            if (!selected.equals(Optional.empty())) {
                //((ArenaUIController) utilities.ui.Loader.loadFXML("layouts/arena.fxml").getController()).initialize();
                //Main.getController().startStageGame(this.playerNamePanel.getText(), selected.get().getKey(), selected.get().getValue()); // TODO: player name
                //Main.getView().getSound().changeMusic("arenaMusic1");
                System.out.println("NAME: " + this.playerNamePanel.getText() + "SHIP: " + selected.get().getKey() + "IMAGE: " + selected.get().getValue());
            } else {
                this.playerNamePanel.setText(ERROR_NOT_SELECTED_SPACESHIP);
            }
        } else {
            this.playerNamePanel.setText(ERROR_REGEX);
        }
    }

    private boolean checkPlayerName(final String name) {
        System.out.println("NAME: " + name);
        return USERNAME_REGEX.asMatchPredicate().test(name);

    }

    private Optional<Pair<EntityID, String>> getSelected() {
        return this.keys.entrySet().stream().filter(ship -> ship.getValue()).map(ship -> ship.getKey()).findFirst();
    }

    public void draw() {
        UIUtilities.resizeAndReposition(this.panel, this.background);
        UIUtilities.resizeAndReposition(this.backgroundImage, BACKGROUND_X, BACKGROUND_Y);
        UIUtilities.resizeAndReposition(this.firstSelectionItem, SELECTION_ONE_X, SELECTION_ONE_Y);
        UIUtilities.resizeAndReposition(this.secondSelectionItem, SELECTION_TWO_X, SELECTION_TWO_Y);
        UIUtilities.resizeAndReposition(this.thirdSelectionItem, SELECTION_THREE_X, SELECTION_THREE_Y);
        UIUtilities.resizeAndReposition(this.startGame, START_GAME_X, START_GAME_Y);
        UIUtilities.resizeAndReposition(this.playerNamePanel, NAME_PANEL_X, NAME_PANEL_Y);
    }

}
