package controller.stagehandler;

import java.util.Collection;

import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.weapon.Weapon.Projectile;

public abstract class BasicBehavior {

    abstract void turn(EnemyShip enemy, PlayerShip player);
    
    abstract void move(EnemyShip enemy, PlayerShip player);
    
    abstract Collection<Projectile> attack(EnemyShip enemy, PlayerShip player);
}
