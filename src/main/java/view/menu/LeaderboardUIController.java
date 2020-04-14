package view.menu;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import controller.leaderboardhandler.LeaderboardHandlerImpl;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import model.ship.PlayerShip.PlayerScore;
import view.display.ScreenUtilities;
import view.image.Loader;
import view.image.ViewComponentUtilities;

/**
 * Handle the UI of a menu that showing the score obtained by
 * the leaderboard file.
 */
public class LeaderboardUIController implements Initializable {

    // X and Y positions of the tableView in percentage relative to the stage.
    private static final double LEADERBOARD_TABLE_X = 50;
    private static final double LEADERBOARD_TABLE_Y = 38;
    private static final double LEADERBOARD_TABLE_TEXT_SIZE = 80;
    private static final double LEADERBOARD_TABLE_CELL_SIZE = 200;
    private static final double LEADERBOARD_TABLE_OFFSET = 180;
    // X and Y positions of the background image in percentage relative to the stage.
    private static final double BACKGROUND_X = 50;
    private static final double BACKGROUND_Y = 50;
    // X and Y positions of the backButton image in percentage relative to the stage.
    private static final double BACK_X = 4;
    private static final double BACK_Y = 7;
    @FXML
    private Pane panel;
    @FXML
    private Rectangle background;
    @FXML
    private ImageView back;
    @FXML
    private ImageView backgroundImage;
    @FXML
    private TableView<PlayerScore> leaderboard;
    @FXML
    private TableColumn<PlayerScore, String> playerName;
    @FXML
    private TableColumn<PlayerScore, Number> playerScore;
    @FXML
    private TableColumn<PlayerScore, Number> levelBeaten;

    /**
     * Initialize the controller after its root element has been completely processed.
     */
    @Override
    public void initialize(final URL location, final ResourceBundle resources) {
        this.playerName.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPlayerName()));
        this.playerScore.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getTotalScore()));
        this.levelBeaten.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getLevelBeaten()));
        this.leaderboard.setItems(getItems());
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
     * Retrieve saved scores. 
     * @return an observable list containing all saved scores
     */
    private ObservableList<PlayerScore> getItems() {
        final ObservableList<PlayerScore> items = FXCollections.observableArrayList();
        new LeaderboardHandlerImpl().getLeaderboard().forEach(e -> items.add(e));
        return items;
    }

    /**
     * Resizes and reposition all elements after the related FXML
     * file is loaded to adapt them to the resolution of the game.
     */
    public final void draw() {
        ViewComponentUtilities.resizeAndReposition(panel, background);
        this.leaderboard.setFixedCellSize(LEADERBOARD_TABLE_CELL_SIZE * ScreenUtilities.getCurrentScaleFactor());
        this.leaderboard.prefHeightProperty().bind(Bindings.size(this.leaderboard.getItems()).multiply(this.leaderboard.getFixedCellSize()).add(LEADERBOARD_TABLE_OFFSET * ScreenUtilities.getCurrentScaleFactor()));
        final StringBuilder textSizeProperty = new StringBuilder();
        textSizeProperty.append("-fx-font-size: ").append(LEADERBOARD_TABLE_TEXT_SIZE * ScreenUtilities.getCurrentScaleFactor()).append(';');
        this.leaderboard.getColumns().forEach(column -> {
            column.setReorderable(false);
            column.setStyle(textSizeProperty.toString());
        });
        this.leaderboard.setPlaceholder(new HBox());
        ViewComponentUtilities.resizeAndReposition(this.leaderboard, LEADERBOARD_TABLE_X, LEADERBOARD_TABLE_Y + (this.leaderboard.getItems().size() / ScreenUtilities.getCurrentScaleFactor()));
        ViewComponentUtilities.resizeAndReposition(this.backgroundImage, BACKGROUND_X, BACKGROUND_Y);
        ViewComponentUtilities.resizeAndReposition(this.back, BACK_X, BACK_Y);
    }
}
