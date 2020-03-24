package controller.stagehandler;

import java.util.List;

import controller.stagehandler.opponentbehaviour.BasicOpponentIAImpl;
import controller.stagehandler.opponentbehaviour.Behaviour;
import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.ship.basic.BasicEnemyShip;
import model.stage.Stage;

public class OpponentHandlerImpl implements OpponentHandler {

    private List<Behaviour> aiList;
    //this is a pointer to the stage
    private static Stage stage;
    
    public OpponentHandlerImpl(final Stage stage) {
        OpponentHandlerImpl.stage = stage;
    }
    
    @Override
    public void reset() {
        for (EnemyShip enemy : stage.enemies()) {
            switch (enemy.getID()) {
            case SPACESHIP_BASIC:
                this.aiList.add(new BasicOpponentIAImpl((BasicEnemyShip) enemy));
                break;
            default:
                break;
            }
        }
    }
    
    @Override
    public void evaluateStrategy() {
        aiList.forEach(ai -> {
            ai.evaluateStrategy();
        });
    }

    @Override
    public void update(final List<EnemyShip> deadEnemies) {
        this.aiList.removeIf(ai -> deadEnemies.contains(ai.getEnemy()));
    }
    
    public static PlayerShip getPlayer() {
        return stage.player();
    }

}
