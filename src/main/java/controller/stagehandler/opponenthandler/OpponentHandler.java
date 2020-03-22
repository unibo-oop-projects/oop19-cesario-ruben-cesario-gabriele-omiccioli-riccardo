package controller.stagehandler.opponenthandler;

import java.util.Collection;

import model.ship.basic.BasicEnemyShip;
import model.ship.basic.BasicPlayerShip;
import model.weapon.Weapon;

public interface OpponentHandler {

    Collection<Weapon.Projectile> attack(BasicEnemyShip enemy, BasicPlayerShip player);

}