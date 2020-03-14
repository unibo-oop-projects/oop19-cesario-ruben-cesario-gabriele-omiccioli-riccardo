package controller.stagehandler;

import java.util.Collection;

import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.weapon.Weapon;

public class OpponentsHandlerImpl implements OpponentsHandler {

    @Override
    public Collection<Weapon.Projectile> attack(EnemyShip enemy, PlayerShip player) {
        switch (enemy.getID()){
        case SPACESHIP_BASIC:
            return new BasicOpponentIAImpl().attack(enemy, player);
        default:
            break;
        }
        return null;
    }
}
