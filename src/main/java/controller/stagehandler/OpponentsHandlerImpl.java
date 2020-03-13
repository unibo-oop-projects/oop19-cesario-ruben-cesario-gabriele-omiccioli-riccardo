package controller.stagehandler;

import java.util.Collection;

import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.weapon.Weapon;

public class OpponentsHandlerImpl {

    private final double TRIGGER_DISTANCE = 30.0D;
    
    public Collection<Weapon.Projectile> attack(EnemyShip enemy, PlayerShip player){
        //se il nemico è abbastanza vicino al player, spara
        //se il nemico è lontano dal player, decelera, ruota verso di lui e accelera verso di lui
        /*if(enemy(player) == TRIGGER_DISTANCE) {
            if (enemy.getRotation() == player.getRotation()) {
                return enemy.shoot();
            }
            else {
                turn(enemy, player);
            }
        }else {
            follow(enemy,player);
        }*/
        return null;
    }
    
    private void turn(EnemyShip enemy, PlayerShip player) {
        
    }

    public void follow(EnemyShip enemy, PlayerShip player) {
    }
}
