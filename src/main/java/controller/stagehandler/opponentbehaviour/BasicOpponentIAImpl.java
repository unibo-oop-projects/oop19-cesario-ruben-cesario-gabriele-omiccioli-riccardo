package controller.stagehandler.opponentbehaviour;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import controller.stagehandler.Time;
import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.ship.basic.BasicEnemyShip;
import model.weapon.Weapon;
import utilities.math.Vector2D;
import utilities.math.Vector2DImpl;

public class BasicOpponentIAImpl implements Behaviour {

   private final BasicEnemyShip enemy;
   private final Map<Weapon, Time> turnToFire = new HashMap<>(); 
   private Vector2D target;
   private PlayerShip player;
   private static final double TRIGGER_DISTANCE = 18.0D;
   private static final double FIELD_OF_VIEW = Math.PI / 10;

   public BasicOpponentIAImpl(final BasicEnemyShip enemy) {
       this.enemy = enemy;
       this.turnToFire.putAll(this.enemy.getWeapons().stream()
               .map(value -> Map.<Weapon, Time>entry(value, new Time()))
               .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)));
   }

   /**
    * {@inheritDoc}
    */
   @Override
   public void evaluateStrategy() {
       this.player = OpponentHandlerImpl.getPlayer();
       this.target = new Vector2DImpl(this.enemy.getPosition(), this.player.getPosition());
       if (isNearThePlayer()) {
           if (canSeeThePlayer()) {
               shoot();
           } else {
               turn();
           }
       } else {
           if (!canSeeThePlayer()) {
               turn();
           }
           move();
       } 
   }

    /**
     * {@inheritDoc} 
     */
    @Override
    public void turn() {
        if (Math.toRadians(this.target.angleOfThisVector() - enemy.getRotation()) % (Math.PI * 2) > (Math.PI)) {
          enemy.rotateClockwise(enemy.getMaxAngularSpeed());
        } else {
          enemy.rotateAnticlockwise(enemy.getMaxAngularSpeed());
        }
    }

    /**
     * {@inheritDoc} 
     */
    @Override
    public void move() {
        if (isNearThePlayer()) {
            this.enemy.decelerate(this.target.multiplyByScalar(enemy.getMaxAcceleration() / this.target.module()));
        } else {
            this.enemy.accelerate(this.target.multiplyByScalar(enemy.getMaxAcceleration() / this.target.module()));
        }
        if (canSeeThePlayer()) {
            this.enemy.decelerate(new Vector2DImpl(this.enemy.getMaxAcceleration() / 5, this.enemy.getRotation()));
        } else {
            this.enemy.accelerate(new Vector2DImpl(this.enemy.getMaxAcceleration() / 5, this.enemy.getRotation()));
        }
    }

    /**
     * {@inheritDoc} 
     */
    @Override
    public void shoot() {
        this.turnToFire.forEach((weapon, time) -> {
            if (time.getElapsedTime() > weapon.getRateOfFire()) {
                this.enemy.getWeapons().get(this.enemy.getWeapons().indexOf(weapon)).shoot(this.enemy.getSpeed().components(), this.enemy.getRotation());
                time = new Time();
            }
        });
    }

    /**
     * {@inheritDoc} 
     */
    @Override
    public EnemyShip getEnemy() {
        return this.enemy;
    }

    private boolean canSeeThePlayer() {
        return (Math.abs(Math.toRadians(this.target.angleOfThisVector()) - enemy.getRotation())) % (Math.PI * 2) <= FIELD_OF_VIEW;
    }

    private boolean isNearThePlayer() {
        return this.enemy.getPosition().distance(this.player.getPosition()) <= TRIGGER_DISTANCE;
    }

}
