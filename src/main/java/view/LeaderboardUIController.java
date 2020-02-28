package view;

import java.net.URL;
import java.util.ResourceBundle;

import controller.leaderboardhandler.LeaderboardHandlerImpl;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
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
        //TODO: RIMUOVERE
        this.leaderboardHandler.save(9000, 8, "Celeste");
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
    }

    /**
     * Retrieve saved scores. 
     * @return an observable list containing all saved scores
     */
    private ObservableList<PlayerScore> getItems(){
        ObservableList<PlayerScore> items = FXCollections.observableArrayList();
        this.leaderboardHandler.getLeaderboard().forEach(e -> items.add(e));
        return items;
    }
}
