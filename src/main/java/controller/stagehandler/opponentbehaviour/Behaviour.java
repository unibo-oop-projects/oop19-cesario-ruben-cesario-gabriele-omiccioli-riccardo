package controller.stagehandler.opponentbehaviour;

import model.ship.EnemyShip;

public interface Behaviour {

     /**
      * Evaluate all enemy's possible actions.
      */
     void evaluateStrategy();

     /**
      * Evaluate when the enemy must shoot at the player.
      */
     void shoot();

     /**
      * Evaluate when the enemy must turn to the player.
      */
     void turn();

     /**
      * Evaluate when the enemy must follow the player.
      */
     void move();

     /**
      * Returns the current enemy.
      * @return the curreny enemy.
      */
     EnemyShip getEnemy();
}
