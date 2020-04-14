package controller.stagehandler.opponentbehaviour;

import java.util.Collection;

import model.ship.EnemyShip;
import model.weapon.Weapon;

/**
 * Defines all possibile actions and controls all enemies' ia must have.
 */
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

     /**
      * Return all projectiles fired by the enemy.
      * @return all projectiles fired by the enemy.
      */
     Collection<Weapon.Projectile> getFiredProjectiles();

}
