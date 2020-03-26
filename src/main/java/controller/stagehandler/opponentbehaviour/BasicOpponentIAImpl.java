package controller.stagehandler.opponentbehaviour;

import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.ship.basic.BasicEnemyShip;
import utilities.math.Point2DImpl;
import utilities.math.Vector2D;
import utilities.math.Vector2DImpl;

public class BasicOpponentIAImpl implements Behaviour {

   private BasicEnemyShip enemy;
   private Vector2D target;
   private PlayerShip player;
   private static final double TRIGGER_DISTANCE = 30.0D;
   private static final double FIELD_OF_VIEW = 10.0D;
    
   public BasicOpponentIAImpl(final BasicEnemyShip enemy) {
       this.enemy = enemy;
       this.target = new Vector2DImpl();
   }
   
   /**
    * {@inheritDoc}
    */
   @Override
   public void evaluateStrategy() {
       this.player = OpponentHandlerImpl.getPlayer();
       //TODO: function that return vector coordinates V(?,?) from A(x1,y1) to B (x2,y2) = V(x2-x1,y2-y1)
       this.target = new Vector2DImpl(new Point2DImpl(this.player.getPosition().getX() - this.enemy.getPosition().getX(), this.player.getPosition().getY() - this.enemy.getPosition().getY()));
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
        /*
        if (Math.abs(this.target.angle()) < Math.abs(this.enemy.getRotation() + 180)) {
          enemy.rotateClockwise(enemy.getMaxAngularSpeed());
        } else {
          enemy.rotateAnticlockwise(enemy.getMaxAngularSpeed());
        }
        */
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
      //this.enemy.getWeapons().forEach(weapon -> weapon.shoot(this.enemy.getSpeed().components(), this.target.angle()));
    }
    
    /**
     * {@inheritDoc} 
     */
    @Override
    public EnemyShip getEnemy() {
        return this.enemy;
    }
    
    private boolean canSeeThePlayer() {
        //TODO: function that retrieve the angle from a vector2D
        //return Math.abs(this.target.angle()-this.enemy.getRotation()) == FIELD_OF_VIEW;
        return false;
    }

    private boolean isNearThePlayer() {
        return this.enemy.getPosition().distance(this.player.getPosition()) == TRIGGER_DISTANCE;
    }

}
