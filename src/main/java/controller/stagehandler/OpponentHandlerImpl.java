package controller.stagehandler;

import java.util.Collection;

import controller.stagehandler.behaviour.BasicOpponentIAImpl;
import model.ship.basic.BasicEnemyShip;
import model.ship.basic.BasicPlayerShip;
import model.weapon.Weapon.Projectile;

public class OpponentHandlerImpl implements OpponentHandler {

    @Override
    public Collection<Projectile> attack(BasicEnemyShip enemy, BasicPlayerShip player) {
        switch (enemy.getID()){
        case SPACESHIP_BASIC:
            return new BasicOpponentIAImpl().attack(enemy, player);
        default:
            break;
        }
        return null;
    }
}
