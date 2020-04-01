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
   private static final double TRIGGER_DISTANCE = 30.0D;
   private static final double FIELD_OF_VIEW = 10.0D;

   public BasicOpponentIAImpl(final BasicEnemyShip enemy) {
       this.enemy = enemy;
       this.turnToFire.putAll(this.enemy.getWeapons().stream()
               .map(value -> Map.<Weapon, Time>entry(value, new Time()))
               .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)));
       this.target = new Vector2DImpl();
   }

   /**
    * {@inheritDoc}
    */
   @Override
   public void evaluateStrategy() {
       this.player = OpponentHandlerImpl.getPlayer();
       this.target = new Vector2DImpl(this.player.getPosition(), this.enemy.getPosition());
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
        if (Math.abs(this.target.angleOfThisVector()) < Math.abs(this.enemy.getRotation() + 180)) {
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
        return Math.abs(this.enemy.getSpeed().angle(this.target)) == FIELD_OF_VIEW;
    }

    private boolean isNearThePlayer() {
        return this.enemy.getPosition().distance(this.player.getPosition()) == TRIGGER_DISTANCE;
    }

}
