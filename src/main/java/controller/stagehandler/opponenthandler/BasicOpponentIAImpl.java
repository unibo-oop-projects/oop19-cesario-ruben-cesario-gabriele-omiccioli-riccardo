package controller.stagehandler.opponenthandler;

import java.security.SecureRandom;
import java.util.Collection;
import java.util.Collections;
import java.util.Random;

import model.ship.basic.BasicEnemyShip;
import model.ship.basic.BasicPlayerShip;
import model.weapon.Weapon.Projectile;

public class BasicOpponentIAImpl implements BasicBehavior {

   private final Random shoot_event = new SecureRandom();
   private final int PROBABILITY_OF_FIRE = 10;
   private final double TRIGGER_DISTANCE = 30.0D;
    
    @Override
    public void turn(BasicEnemyShip enemy, BasicPlayerShip player) {
        //TODO: all rotate methods have to be their argument divided by a number of step
        if (player.getRotation() <= 180) {
            if (enemy.getRotation() > (180+player.getRotation())) {
                enemy.rotateClockwise(360-enemy.getRotation()+player.getRotation()); //TODO: inside rotateClockwise/anticlock replace T.getRotation() with omega velocity.
            }else {
                enemy.rotateAnticlockwise(enemy.getRotation()-player.getRotation());
            }
        }else {
            if (enemy.getRotation() < (180-player.getRotation())) {
                enemy.rotateAnticlockwise(360-player.getRotation()+enemy.getRotation());
            }else {
                enemy.rotateClockwise(player.getRotation()-enemy.getRotation());
            }
        }
    }
    
    @Override
    public void move(BasicEnemyShip enemy, BasicPlayerShip player) {
        //TODO: the change cant' be instantaneous, it must divided by frame per second
        //Es: actual velocity = 100. Velocity to reach = 50 --> 5 step with -10 to decelerate (optional with turning)
        //Then change event and accelerate
        //decelerate and accelerate are considered to be a single turn event
        //enemy.decelerate(acceleration);
        if (!canSeeThePlayer(enemy, player))
            turn(enemy, player);
        //TODO: implement getVelocity() to EnemyShip.
        //enemy.accelerate(new Vector2D(new Point2D(enemy.getPosition().getX()-player.getPosition().getX(),enemy.getPosition().getY()-enemy.getPosition().getY())));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Collection<Projectile> attack(BasicEnemyShip enemy, BasicPlayerShip player) {
      //se il nemico è abbastanza vicino al player, spara
        //se il nemico è lontano dal player, decelera, ruota verso di lui e accelera verso di lui
        /* TODO
        if(isNearThePlayer(enemy,player)) {
            if (canSeeThePlayer(enemy, player)) {
                if (this.shoot_event.nextInt(PROBABILITY_OF_FIRE) == 0)
                return enemy.shoot();
            }
            else {
                turn(enemy, player);
            }
        }else {
            move(enemy,player);
        }
        */
        return Collections.emptyList();
    }
    
    private boolean canSeeThePlayer(BasicEnemyShip enemy, BasicPlayerShip player) {
        return enemy.getRotation() == player.getRotation();
    }

    private boolean isNearThePlayer(BasicEnemyShip enemy, BasicPlayerShip player) {
        double distance = Math.sqrt(Math.pow(enemy.getPosition().getX()-player.getPosition().getX(), 2) +
                Math.pow(enemy.getPosition().getY()-player.getPosition().getY(), 2));
        return distance == TRIGGER_DISTANCE;
    }

}
