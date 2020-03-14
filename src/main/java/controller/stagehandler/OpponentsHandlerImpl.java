package controller.stagehandler;

import java.util.Collection;

import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.weapon.Weapon;
import utilities.Point2D;
import utilities.Vector2D;

public class OpponentsHandlerImpl {

    //private final double TRIGGER_DISTANCE = 30.0D;
    
    public void activate(EnemyShip enemy, PlayerShip player) {
        switch (enemy.getID()){
        case SPACESHIP_BASIC:
            break;
        default:
            break;
        }
    }
    /*public boolean isHit(EnemyShip enemy, Collection<Weapon.Projectile> playerProjectiles) {
        return playerProjectiles.stream()
                                .filter(projectile -> projectile.getRadialHitbox() == enemy.getRadialHitbox())
                                .count() > 0;
    }
    
    public Collection<Weapon.Projectile> attack(EnemyShip enemy, PlayerShip player){
        //se il nemico è abbastanza vicino al player, spara
        //se il nemico è lontano dal player, decelera, ruota verso di lui e accelera verso di lui
        if(isNearThePlayer(enemy,player)) {
            if (canSeeThePlayer(enemy, player)) {
                return enemy.shoot();
            }
            else {
                turn(enemy, player);
            }
        }else {
            follow(enemy,player);
        }
        return null;
    }
    
    private boolean canSeeThePlayer(EnemyShip enemy, PlayerShip player) {
        return enemy.getRotation() == player.getRotation();
    }

    private boolean isNearThePlayer(EnemyShip enemy, PlayerShip player) {
        //double distance = Math.sqrt(Math.pow(enemy.getPosition.getX()-player.getPosition.getX(), 2) +
        //        Math.pow(enemy.getPosition.getY()-player.getPosition.getY());
        //return distance == TRIGGER_DISTANCE
        return true;
    }

    private void turn(EnemyShip enemy, PlayerShip player) {
        enemy.rotateClockwise(player.getRotation()-enemy.getRotation());
    }

    public void follow(EnemyShip enemy, PlayerShip player) {
        //TODO: the change cant' be instantaneous, it must divided by frame per second
        enemy.decelerateByDrag();
        turn(enemy, player);
        //enemy.accelerate(new Vector2D(new Point2D(enemy.getPosition().getX()-player.getPosition().getX(),enemy.getPosition().getY()-enemy.getPosition().getY())));
        
    }*/
}
