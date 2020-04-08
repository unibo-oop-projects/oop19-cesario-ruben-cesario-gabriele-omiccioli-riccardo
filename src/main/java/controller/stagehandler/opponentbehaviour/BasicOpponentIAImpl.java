package controller.stagehandler.opponentbehaviour;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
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
   private final Collection<Weapon.Projectile> fired;
   private Vector2D target;
   private PlayerShip player;
   private static final double TRIGGER_DISTANCE = 20.0D;
   private static final double TRIGGER_DISTANCE_TOLERANCE = 3.0D;
   private static final double FIELD_OF_VIEW = Math.PI / 12;
   private static final double FIELD_OF_VIEW_TOLERANCE = Math.PI / 30;

   public BasicOpponentIAImpl(final BasicEnemyShip enemy) {
       this.enemy = enemy;
       this.turnToFire.putAll(this.enemy.getWeapons().stream()
               .map(value -> Map.<Weapon, Time>entry(value, new Time()))
               .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)));
       this.fired = new ArrayList<>();
   }

   /**
    * {@inheritDoc}
    */
   @Override
   public void evaluateStrategy() {
       this.player = OpponentHandlerImpl.getPlayer();
       this.target = new Vector2DImpl(this.enemy.getPosition(), this.player.getPosition());
       /*TODO DEBUG System.out.println("VEDO IL PLAYER?\t" + (((Math.abs(((this.target.angleOfThisVector()) - (this.enemy.getRotation()))) - FIELD_OF_VIEW) <= FIELD_OF_VIEW_TOLERANCE) ? "VERO" : "FALSO")); */
       /*TODO DEBUG System.out.println("SONO VICINO AL PLAYER?\t" + ((this.enemy.getPosition().distance(this.player.getPosition()) <= TRIGGER_DISTANCE) ? "VERO" : "FALSO")); */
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
       } 
       move();
   }

    /**
     * {@inheritDoc} 
     */
    @Override
    public void turn() {
        if ((this.target.angleOfThisVector() - enemy.getRotation()) % (Math.PI * 2) > (Math.PI)) {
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
        /*TODO DEBUG System.out.println("DISTANZA DAL PLAYER: " + (Math.abs(this.enemy.getPosition().distance(this.player.getPosition()) - TRIGGER_DISTANCE))); */
        if (enemy.getSpeed().equals(new Vector2DImpl())) {
            /*TODO DEBUG System.out.println("ACCELERO DA FERMO"); */
            this.enemy.accelerate(new Vector2DImpl(this.enemy.getMaxAcceleration(), this.enemy.getRotation()));
        } else if (Math.abs(this.enemy.getPosition().distance(this.player.getPosition()) - TRIGGER_DISTANCE) > TRIGGER_DISTANCE_TOLERANCE) {
            /*TODO DEBUG System.out.println("CONTROLLO I 3 CASI DI MOVIMENTO:"); */
            if (!isNearThePlayer() && canSeeThePlayer()) {
                this.enemy.accelerate(this.target.multiplyByScalar(this.enemy.getMaxAcceleration() / this.target.module()));
                /*TODO DEBUG System.out.println("ACCELERO VERSO IL PLAYER: SONO LONTANO MA LO VEDO"); */
            } else if (isNearThePlayer() && canSeeThePlayer()) {
                /*TODO DEBUG System.out.println("DECELERO DAL PLAYER: SONO VICINO E LO VEDO"); */
                this.enemy.decelerate(this.target.multiplyByScalar(this.enemy.getMaxAcceleration() / this.target.module()));
            } else if (isNearThePlayer() && !canSeeThePlayer()) {
                /*TODO DEBUG System.out.println("DECELERO DAL PLAYER: SONO VICINO MA NON LO VEDO"); */
                this.enemy.decelerate(new Vector2DImpl(this.enemy.getMaxAcceleration(), this.enemy.getRotation()));
            }
        } else {
            /*TODO DEBUG System.out.println("NESSUN MOVIMENTO AVVENUTO"); */
        }
        /*TODO DEBUG System.out.println("---------------------------------------------------------------------------------------------------"); */
    }


    /**
     * {@inheritDoc} 
     */
    @Override
    public void shoot() {
        for (Entry<Weapon, Time> weapon : this.turnToFire.entrySet()) {
            if (weapon.getValue().getElapsedTime() > weapon.getKey().getRateOfFire()) {
                this.fired.addAll(weapon.getKey().shoot(this.player.getPosition().translate(this.player.getSpeed().components()), this.player.getRotation()));
                weapon.setValue(new Time());
            }
        }
    }

    /**
     * {@inheritDoc} 
     */
    @Override
    public EnemyShip getEnemy() {
        return this.enemy;
    }

    /**
     * {@inheritDoc} 
     */
    @Override
    public Collection<Weapon.Projectile> getFiredProjectiles() {
        Collection<Weapon.Projectile> fired = new ArrayList<>(this.fired);
        this.fired.clear();
        return fired;
    }

    private boolean canSeeThePlayer() {
        /*TODO DEBUG System.out.println("ENTRO NELLA CONDIZIONE CAN_SEE_THE_PLAYER"); */
        /*TODO DEBUG System.out.println("TARGET ANGLE: " + this.target.angleOfThisVector() + "\tENEMY SPEED: " + this.enemy.getSpeed() + "\t ENEMY ROTATION: " + enemy.getRotation()); */
        /*TODO DEBUG System.out.println("ANGOLO (angle): \t\t" + (this.target.angleOfThisVector() - this.enemy.getRotation()) + "\tFIELD_OF_VIEW: " + FIELD_OF_VIEW); */
        /*TODO DEBUG System.out.println("ANGOLO Math.abs(angle): \t" + Math.abs((this.target.angleOfThisVector() - this.enemy.getRotation())) + "\tFIELD_OF_VIEW: " + FIELD_OF_VIEW); */
        /*TODO DEBUG System.out.println("ANGOLO Math.abs(angle) % 2PI:   " + Math.abs((this.target.angleOfThisVector() - this.enemy.getRotation())) % (Math.PI * 2) + "\tFIELD_OF_VIEW: " + FIELD_OF_VIEW); */
        /*TODO DEBUG System.out.println("ANGOLO Math.abs(MAth.abs(angle) % 2PI:   " + ((Math.abs(this.target.angleOfThisVector()) - Math.abs(this.enemy.getRotation()))) % (Math.PI * 2) + "\tFIELD_OF_VIEW: " + FIELD_OF_VIEW); */
        return (Math.abs(((this.target.angleOfThisVector()) - (this.enemy.getRotation()))) - FIELD_OF_VIEW) <= FIELD_OF_VIEW_TOLERANCE;
    }

    private boolean isNearThePlayer() {
        return this.enemy.getPosition().distance(this.player.getPosition()) <= TRIGGER_DISTANCE;
    }

}
