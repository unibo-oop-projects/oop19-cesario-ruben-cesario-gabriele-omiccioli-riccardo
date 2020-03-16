package controller.stagehandler;

import java.util.Collection;

import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.weapon.Weapon.Projectile;

public abstract class BasicBehavior {

    abstract void turn(EnemyShip enemy, PlayerShip player);
    
    abstract void move(EnemyShip enemy, PlayerShip player);
    
    /**
     * Try to shoot at the player, checking these conditions:
     * -the enemy 
     * @param enemy
     * @param player
     * @return
     */
    abstract Collection<Projectile> attack(EnemyShip enemy, PlayerShip player);
}
