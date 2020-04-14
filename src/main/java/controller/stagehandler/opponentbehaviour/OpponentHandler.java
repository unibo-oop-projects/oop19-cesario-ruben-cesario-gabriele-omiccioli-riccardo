package controller.stagehandler.opponentbehaviour;

import java.util.Collection;

import model.ship.EnemyShip;
import model.weapon.Weapon;

/**
 * Handles the creation and update of all enemies'ia
 * and the projectiles fired by them.
 */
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
   void update(Collection<EnemyShip> deadEnemies);

   /**
    * Return all the projectiles fired by all enemies in the screen.
    * @return all the projectiles fired by all enemies in the screen.
    */
   Collection<Weapon.Projectile> getProjectiles();

}
