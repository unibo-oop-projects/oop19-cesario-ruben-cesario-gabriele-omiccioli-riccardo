package controller.stagehandler;

import java.util.Collection;

import model.ship.basic.BasicEnemyShip;
import model.ship.basic.BasicPlayerShip;
import model.weapon.Weapon;

public interface OpponentsHandler {

    Collection<Weapon.Projectile> attack(BasicEnemyShip enemy, BasicPlayerShip player);

}