package controller.stagehandler;

import java.util.Collection;

import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.weapon.Weapon;

public interface Move {

    public void move(EnemyShip enemy, PlayerShip player);
}
