package controller.stagehandler;

import java.util.Collection;

import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.weapon.Weapon;

public interface Turn {

    public void turn(EnemyShip enemy, PlayerShip player);
}
