package controller.stagehandler.behaviour;

import java.util.List;

import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.stage.Stage;

public class OpponentHandlerImpl implements OpponentHandler {

    private List<Behavior> ia;
    static Stage stage;
    
    public OpponentHandlerImpl(Stage stage) {
        //it is a pointer to the stage
        this.stage = stage;
    }
    
    @Override
    public void reset() {
        
    }
    
    @Override
    public void evaluateStrategy() {
        
        
    }

    @Override
    public void update(List<EnemyShip> deadEnemies) {
        
    }
    
    static PlayerShip getPlayer() {
        return stage.player();
    }

}
