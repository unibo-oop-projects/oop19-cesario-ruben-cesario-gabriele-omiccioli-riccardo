package view;

import java.net.URL;
import java.util.ResourceBundle;

import controller.leaderboardhandler.LeaderboardHandlerImpl;
import controller.stagehandler.playerhandler.PlayerHandlerImpl;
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
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import model.ship.PlayerShip.PlayerScore;
import utilities.ui.ScreenUtilities;
import utilities.ui.UIUtilities;

public class LeaderboardUIController implements Initializable {

    // X and Y positions of the tableView in percentage relative to the stage.
    private static final double LEADERBOARD_TABLE_X = 50;
    private static final double LEADERBOARD_TABLE_Y = 60;
    private static final double LEADERBOARD_TABLE_TEXT_SIZE = 80;
    private static final double LEADERBOARD_TABLE_CELL_SIZE = 200;
    private static final double LEADERBOARD_TABLE_OFFSET = 180;
    // X and Y positions of the background image in percentage relative to the stage.
    private static final double BACKGROUND_X = 50;
    private static final double BACKGROUND_Y = 50;
    private final LeaderboardHandlerImpl leaderboardHandler;
    @FXML private Pane panel;
    @FXML private Rectangle background;
    @FXML private ImageView backgroundImage;
    @FXML private TableView<PlayerScore> leaderboard;
    @FXML private TableColumn<PlayerScore, String> playerName;
    @FXML private TableColumn<PlayerScore, Number> playerScore;
    @FXML private TableColumn<PlayerScore, Number> levelBeaten;

    public LeaderboardUIController() {
        this.leaderboardHandler = new LeaderboardHandlerImpl();
    }
    /**
     * Called to initialize a controller after its root element has been completely processed.
     */
    @Override
    public void initialize(final URL location, final ResourceBundle resources) {
        this.playerName.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPlayerName()));
        this.playerScore.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getTotalScore()));
        this.levelBeaten.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getLevelBeaten()));
        this.leaderboard.setItems(getItems());
        new PlayerHandlerImpl();
    }

    /**
     * Retrieve saved scores. 
     * @return an observable list containing all saved scores
     */
    private ObservableList<PlayerScore> getItems() {
        ObservableList<PlayerScore> items = FXCollections.observableArrayList();
        //this.leaderboardHandler.getLeaderboard().forEach(e -> items.add(e));
        //TODO remove
        items.add(new PlayerScore("Marco", 1500, 3));
        items.add(new PlayerScore("Luigi", 100, 1));
        items.add(new PlayerScore("Franco", 13000, 20));
        items.add(new PlayerScore("Giovanna", 4000, 5));
        items.add(new PlayerScore("Francesco", 500, 2));
        items.add(new PlayerScore("Riccardo", 3000, 4));
        items.add(new PlayerScore("Giovanna", 2500, 4));
        items.add(new PlayerScore("Ashley", 200, 1));
        items.add(new PlayerScore("Luna", 10, 1));
        items.add(new PlayerScore("Perdente", 5, 0));
        return items;
    }

    // This function resizes and reposition all elements when the related FXML file is loaded to adapt them to the resolution of the game
    public final void draw() {
        UIUtilities.resizeAndReposition(panel, background);
        this.leaderboard.setFixedCellSize(LEADERBOARD_TABLE_CELL_SIZE * ScreenUtilities.getCurrentScaleFactor());
        this.leaderboard.prefHeightProperty().bind(Bindings.size(this.leaderboard.getItems()).multiply(this.leaderboard.getFixedCellSize()).add(LEADERBOARD_TABLE_OFFSET * ScreenUtilities.getCurrentScaleFactor()));
        StringBuilder textSizeProperty = new StringBuilder();
        textSizeProperty.append("-fx-font-size: ").append(LEADERBOARD_TABLE_TEXT_SIZE * ScreenUtilities.getCurrentScaleFactor()).append(";");
        this.leaderboard.getColumns().forEach(column -> column.setStyle(textSizeProperty.toString()));
        UIUtilities.resizeAndReposition(this.leaderboard, LEADERBOARD_TABLE_X, LEADERBOARD_TABLE_Y);
        UIUtilities.resizeAndReposition(this.backgroundImage, BACKGROUND_X, BACKGROUND_Y);
    }
}
