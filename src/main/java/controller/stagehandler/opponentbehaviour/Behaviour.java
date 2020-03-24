package controller.stagehandler.opponentbehaviour;

import model.ship.EnemyShip;

public interface Behaviour {

     /**
      * Tells the enemy how to act.
      */
     void evaluateStrategy();
     
     /**
      * Causes the enemy to shoot at the player.
      */
     void shoot();
     
     /**
      * Turns the enemy to the player.
      */
     void turn();
    
     /**
      * Moves the enemy to follow the player.
      */
     void move();
     
     /**
      * Returns the current enemy.
      * @return the curreny enemy.
      */
     EnemyShip getEnemy();
}
