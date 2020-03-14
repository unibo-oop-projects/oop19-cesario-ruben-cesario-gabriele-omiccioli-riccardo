package controller.stagehandler;

import java.util.Collection;

import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.weapon.Weapon;
import utilities.Point2D;
import utilities.Vector2D;

public class OpponentsHandlerImpl implements Attack {

    public Collection<Weapon.Projectile> attack(EnemyShip enemy, PlayerShip player) {
        switch (enemy.getID()){
        case SPACESHIP_BASIC:
            return new BasicOpponentIA().attack(enemy, player);
        default:
            break;
        }
        return null;
    }
}
