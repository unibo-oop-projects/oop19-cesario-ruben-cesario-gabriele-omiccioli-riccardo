package controller.stagehandler;

import java.util.Collection;

import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.weapon.Weapon;

public interface OpponentsHandler {

    Collection<Weapon.Projectile> attack(EnemyShip enemy, PlayerShip player);

}