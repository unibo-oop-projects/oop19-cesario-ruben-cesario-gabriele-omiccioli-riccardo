package view;

import java.net.URL;
import java.util.ResourceBundle;

import com.google.common.util.concurrent.SettableFuture;

import controller.leaderboardhandler.LeaderboardHandlerImpl;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import model.ship.PlayerShip.PlayerScore;

/**
 * 
 * @author Ruben
 *
 */
public class LeaderboardUIController implements Initializable {

    private final LeaderboardHandlerImpl leaderboardHandler;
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
    public void initialize(URL location, ResourceBundle resources) {
        this.playerName.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPlayerName()));
        this.playerScore.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getTotalScore()));
        this.levelBeaten.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getLevelBeaten()));
        this.leaderboard.setItems(getItems());
        this.leaderboard.setFixedCellSize(50);
        this.leaderboard.prefHeightProperty().bind(Bindings.size(this.leaderboard.getItems()).multiply(this.leaderboard.getFixedCellSize()).add(30));
    }

    /**
     * Retrieve saved scores. 
     * @return an observable list containing all saved scores
     */
    private ObservableList<PlayerScore> getItems(){
        ObservableList<PlayerScore> items = FXCollections.observableArrayList();
        //this.leaderboardHandler.getLeaderboard().forEach(e -> items.add(e));
        //TODO remove
        items.add(new PlayerScore(1500, 3, "Marco"));
        items.add(new PlayerScore(100, 1, "Luigi"));
        items.add(new PlayerScore(13000, 20, "Franco"));
        items.add(new PlayerScore(4000, 5, "Giovanna"));
        items.add(new PlayerScore(500, 2, "Francesco"));
        items.add(new PlayerScore(3000, 4, "Riccardo"));
        items.add(new PlayerScore(2500, 4, "Giovanna"));
        items.add(new PlayerScore(200, 1, "Ashley"));
        items.add(new PlayerScore(10, 1, "Luna"));
        items.add(new PlayerScore(5, 0, "Perdente"));
        return items;
    }
}
