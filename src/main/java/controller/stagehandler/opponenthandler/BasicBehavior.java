package controller.stagehandler.opponenthandler;

import java.util.Collection;

import model.ship.basic.BasicEnemyShip;
import model.ship.basic.BasicPlayerShip;
import model.weapon.Weapon;

public interface BasicBehavior {

     void turn(BasicEnemyShip enemy, BasicPlayerShip player);
    
     void move(BasicEnemyShip enemy, BasicPlayerShip player);
    
    /**
     * Try to shoot at the player, checking these conditions:
     * -the enemy 
     * @param enemy
     * @param player
     * @return
     */
     Collection<Weapon.Projectile> attack(BasicEnemyShip enemy, BasicPlayerShip player);
}
