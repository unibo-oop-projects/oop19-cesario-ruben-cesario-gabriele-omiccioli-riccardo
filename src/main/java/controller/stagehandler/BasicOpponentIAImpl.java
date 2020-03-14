package controller.stagehandler;

import java.util.Collection;
import java.util.Collections;

import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.weapon.Weapon.Projectile;

public class BasicOpponentIAImpl extends BasicBehavior {

   //private final double TRIGGER_DISTANCE = 30.0D;
    
    @Override
    public void turn(EnemyShip enemy, PlayerShip player) {
        enemy.rotateClockwise(player.getRotation()-enemy.getRotation());
    }
    
    @Override
    public void move(EnemyShip enemy, PlayerShip player) {
        //TODO: the change cant' be instantaneous, it must divided by frame per second
        //Es: actual velocity = 100. Velocity to reach = 50 --> 5 step with -10 to decelerate (optional with turning)
        //Then change event and accelerate
        //decelerate and accelerate are considered to be a single turn event
        //enemy.decelerate(acceleration);
        turn(enemy, player);
        //enemy.accelerate(new Vector2D(new Point2D(enemy.getPosition().getX()-player.getPosition().getX(),enemy.getPosition().getY()-enemy.getPosition().getY())));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Collection<Projectile> attack(EnemyShip enemy, PlayerShip player) {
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
            move(enemy,player);
        }
        return Collections.emptyList();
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

}
