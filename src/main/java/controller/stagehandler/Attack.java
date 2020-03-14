package controller.stagehandler;

import java.util.Collection;

import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.weapon.Weapon;

public interface Attack {

    public Collection<Weapon.Projectile> attack(EnemyShip enemy, PlayerShip player);
    
}
