package controller.stagehandler.opponentbehaviour;

import java.util.List;

import model.ship.EnemyShip;

public interface OpponentHandler {

   /**
    * Demands all alive enemies'ia to manage them.
    */
   void invoke();
   
   /**
    * Create a new IA for each enemy present in the current stage.
    */
   void reset();
   
   /**
    * Remove the IA of dead enemies.
    * @param deadEnemies
    */
   void update(List<EnemyShip> deadEnemies);

}
