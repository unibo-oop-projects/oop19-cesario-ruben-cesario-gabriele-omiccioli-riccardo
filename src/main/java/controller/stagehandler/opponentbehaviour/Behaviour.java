package controller.stagehandler.opponentbehaviour;

import model.ship.EnemyShip;

public interface Behaviour {

     void turn();
    
     void move();
    
    /**
     * Try to shoot at the player
     */
     void evaluateStrategy();
     
     EnemyShip getEnemy();
}
