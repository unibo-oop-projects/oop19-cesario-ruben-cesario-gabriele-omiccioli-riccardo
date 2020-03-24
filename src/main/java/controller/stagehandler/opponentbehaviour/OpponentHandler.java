package controller.stagehandler.opponentbehaviour;

import java.util.List;

import model.ship.EnemyShip;

public interface OpponentHandler {

   void evaluateStrategy();
   
   void reset();
   
   void update(List<EnemyShip> deadEnemies);

}