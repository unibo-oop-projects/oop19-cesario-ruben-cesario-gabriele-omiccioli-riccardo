[1mdiff --git a/src/main/java/controller/MainController.java b/src/main/java/controller/MainController.java[m
[1mindex dc3f303..6542efd 100644[m
[1m--- a/src/main/java/controller/MainController.java[m
[1m+++ b/src/main/java/controller/MainController.java[m
[36m@@ -75,21 +75,21 @@[m [mpublic class MainController implements Controller {[m
         @Override[m
         public void run() {[m
             while (!stageHandler.isGameOver()) {[m
[31m-                while (!this.isPaused) {[m
[31m-                    stageHandler.nextTurn();[m
[32m+[m[32m                stageHandler.nextTurn();[m
[32m+[m[32m                try {[m
[32m+[m[32m                    Thread.sleep(Time.MS_TIME_FRAME);[m
[32m+[m[32m                } catch (InterruptedException e) {[m
[32m+[m[32m                    System.out.println("MainController.StageAgent was interrupted during sleep:" + e.getMessage());[m
[32m+[m[32m                    System.exit(1);[m
[32m+[m[32m                }[m
[32m+[m[32m                while (this.isPaused) {[m
                     try {[m
[31m-                        Thread.sleep(Time.TIME_FRAME);[m
[32m+[m[32m                        resumeSignal.wait();[m
                     } catch (InterruptedException e) {[m
[31m-                        System.out.println("MainController.StageAgent was interrupted during sleep:" + e.getMessage());[m
[32m+[m[32m                        System.out.println("MainController.StageAgent was interrupted during wait:" + e.getMessage());[m
                         System.exit(1);[m
                     }[m
                 }[m
[31m-                try {[m
[31m-                    resumeSignal.wait();[m
[31m-                } catch (InterruptedException e) {[m
[31m-                    System.out.println("MainController.StageAgent was interrupted during wait:" + e.getMessage());[m
[31m-                    System.exit(1);[m
[31m-                }[m
             }[m
             new LeaderboardHandlerImpl().save(stageHandler.getFinalScore());[m
         }[m
[1mdiff --git a/src/main/java/controller/stagehandler/StageHandlerImpl.java b/src/main/java/controller/stagehandler/StageHandlerImpl.java[m
[1mindex 00cb8cb..6cb9d9e 100644[m
[1m--- a/src/main/java/controller/stagehandler/StageHandlerImpl.java[m
[1m+++ b/src/main/java/controller/stagehandler/StageHandlerImpl.java[m
[36m@@ -13,7 +13,7 @@[m [mimport controller.stagehandler.playerhandler.PlayerHandlerImpl;[m
 import javafx.application.Platform;[m
 import model.Stage;[m
 import model.StageImpl;[m
[31m-import model.entity.Entity;[m
[32m+[m[32mimport model.entity.CollidableEntity;[m
 import model.entity.EntityID;[m
 import model.entity.MovingEntity;[m
 import model.ship.EnemyShip;[m
[36m@@ -37,7 +37,7 @@[m [mpublic class StageHandlerImpl {[m
     public static final Point2DImpl STAGE_CENTER = new Point2DImpl(STAGE_WIDTH / 2, STAGE_HEIGHT / 2);[m
 [m
     private static final int MIN_ENEMYQUANTITY = 1;[m
[31m-    private static final int MAX_ENEMYQUANTITY = 6;[m
[32m+[m[32m    private static final int MAX_ENEMYQUANTITY = MIN_ENEMYQUANTITY + 5;[m
     private static final double MIN_SPAWNING_DISTANCE = Math.min(STAGE_WIDTH, STAGE_HEIGHT) / 4;[m
 [m
     private static final BasicSpaceShipFactory FACTORY = new BasicSpaceShipFactory();[m
[36m@@ -80,10 +80,12 @@[m [mpublic class StageHandlerImpl {[m
         this.collisionHandler.checkCollisions();[m
         this.analyzeStageChanges();[m
         this.terminateTurn();[m
[32m+[m[32m        /*TODO: DEBUG */ System.out.println("TURN: " + Time.getCurrentTurn());[m
[32m+[m[32m        /*TODO: DEBUG System.out.println("Player: " + ((model.ship.basic.BasicSpaceShip) this.stage.player()).getHealth());[m
[32m+[m[32m        /*TODO: DEBUG System.out.println("Player: " + this.stage.player());[m
[32m+[m[32m        /*TODO: DEBUG System.out.println("Enemy: " + this.stage.enemies());[m
[32m+[m[32m        /*TODO: DEBUG System.out.println();*/[m
         Time.elapse();[m
[31m-        /*TODO: DEBUG*/ System.out.println("Player: " + ((model.entity.MovingEntityImpl) this.stage.player()));[m
[31m-        /*TODO: DEBUG*/ System.out.println("Enemy: " + ((this.stage.enemies())));[m
[31m-        /*TODO: DEBUG*/ System.out.println();[m
     }[m
 [m
     /**[m
[36m@@ -122,6 +124,9 @@[m [mpublic class StageHandlerImpl {[m
     private void startTurn() {[m
         this.opponentHandler.invoke();[m
         this.playerHandler.computeAction();[m
[32m+[m[32m        this.stage.spawnProjectiles(this.playerHandler.getFired());[m
[32m+[m[32m        //TODO spawnare i proiettili sparati dai nemici[m
[32m+[m[32m        /*TODO DEBUG System.out.println(stage.projectiles()); */[m
     }[m
     /**[m
      * Moves the player, each enemy and each projectile.[m
[36m@@ -145,11 +150,12 @@[m [mpublic class StageHandlerImpl {[m
         for (final EnemyShip enemy : this.stage.enemies()) {[m
             if (enemy.isnt()) {[m
                 this.despawnedEnemyList.add(enemy);[m
[31m-                /*TODO: delegates to playerhandler?*/this.stage.player().getPlayerScore().addScorePoints(enemy.getScorePoints());[m
[32m+[m[32m                this.playerHandler.addScore(enemy.getScorePoints());[m
             }[m
         }[m
         for (final Projectile projectile : this.stage.projectiles()) {[m
             if (projectile.isnt() || !isEntityInStage(projectile)) {[m
[32m+[m[32m                System.out.println("1");[m
                 this.despawnedProjectileList.add(projectile);[m
             }[m
         }[m
[36m@@ -166,7 +172,7 @@[m [mpublic class StageHandlerImpl {[m
         this.despawnedProjectileList.clear();[m
         if (this.isLevelCompleted()) {[m
             this.loadNewLevel();[m
[31m-            /*TODO: delegates to playerhandler?*/this.stage.player().getPlayerScore().incrementLevelBeaten();[m
[32m+[m[32m            this.playerHandler.beatLevel();[m
         }[m
         Platform.runLater(() -> this.view.refreshArena());[m
     }[m
[36m@@ -204,9 +210,9 @@[m [mpublic class StageHandlerImpl {[m
      * @param entity : the specified entity.[m
      * @return true if the specified entity is within the playable stage; false otherwise.[m
      */[m
[31m-    private boolean isEntityInStage(final Entity entity) {[m
[31m-        return entity.getPosition().getX() >= 0 && entity.getPosition().getX() <= STAGE_WIDTH[m
[31m-            && entity.getPosition().getY() >= 0 && entity.getPosition().getY() <= STAGE_HEIGHT;[m
[32m+[m[32m    private boolean isEntityInStage(final CollidableEntity entity) {[m
[32m+[m[32m        return entity.getPosition().getX() >= entity.getRadialHitbox() && entity.getPosition().getX() <= STAGE_WIDTH - entity.getRadialHitbox()[m
[32m+[m[32m            && entity.getPosition().getY() >= entity.getRadialHitbox() && entity.getPosition().getY() <= STAGE_HEIGHT - entity.getRadialHitbox();[m
     }[m
 [m
     /**[m
[36m@@ -224,17 +230,18 @@[m [mpublic class StageHandlerImpl {[m
      * the lower bound in case of underflow and with the upper bound in case of overflow.[m
      * @param entity : the specified entity.[m
      */[m
[31m-    private void correctPosition(final Entity entity) {[m
[32m+[m[32m    private void correctPosition(final CollidableEntity entity) {[m
         final Point2DImpl correctedPosition = new Point2DImpl(entity.getPosition().getX(), entity.getPosition().getY());[m
[31m-        if (entity.getPosition().getX() < 0) {[m
[31m-            correctedPosition.setX(0);[m
[31m-        } else if (entity.getPosition().getX() > STAGE_WIDTH) {[m
[31m-            correctedPosition.setX(STAGE_WIDTH);[m
[32m+[m[32m        final double entityRadius = entity.getRadialHitbox();[m
[32m+[m[32m        if (entity.getPosition().getX() < entityRadius) {[m
[32m+[m[32m            correctedPosition.setX(entityRadius);[m
[32m+[m[32m        } else if (entity.getPosition().getX() > STAGE_WIDTH - entityRadius) {[m
[32m+[m[32m            correctedPosition.setX(STAGE_WIDTH - entityRadius);[m
         }[m
[31m-        if (entity.getPosition().getY() < 0) {[m
[31m-            correctedPosition.setY(0);[m
[31m-        } else if (entity.getPosition().getY() > STAGE_HEIGHT) {[m
[31m-            correctedPosition.setY(STAGE_HEIGHT);[m
[32m+[m[32m        if (entity.getPosition().getY() < entityRadius) {[m
[32m+[m[32m            correctedPosition.setY(entityRadius);[m
[32m+[m[32m        } else if (entity.getPosition().getY() > STAGE_HEIGHT - entityRadius) {[m
[32m+[m[32m            correctedPosition.setY(STAGE_HEIGHT - entityRadius);[m
         }[m
         entity.resetPosition(correctedPosition);[m
     }[m
[1mdiff --git a/src/main/java/controller/stagehandler/Time.java b/src/main/java/controller/stagehandler/Time.java[m
[1mindex b6495cd..2090d6f 100644[m
[1m--- a/src/main/java/controller/stagehandler/Time.java[m
[1m+++ b/src/main/java/controller/stagehandler/Time.java[m
[36m@@ -5,9 +5,9 @@[m [mpackage controller.stagehandler;[m
  */[m
 public class Time {[m
 [m
[31m-    private static final int MAX_FPS = 1;[m
[31m-    /** The time between one frame and the next one. */[m
[31m-    public static final long TIME_FRAME = java.time.Duration.ofSeconds(1 / MAX_FPS).toMillis();[m
[32m+[m[32m    private static final int MAX_FPS = 60;[m
[32m+[m[32m    /** The time between one frame and the next one in milliseconds. */[m
[32m+[m[32m    public static final long MS_TIME_FRAME = 1000 / MAX_FPS;[m
     private static int turnCounter;[m
     private final int turn;[m
 [m
[36m@@ -35,5 +35,13 @@[m [mpublic class Time {[m
     public static void elapse() {[m
        Time.turnCounter++;[m
     }[m
[32m+[m[32m    /**[m
[32m+[m[32m     * Returns the current turn.[m
[32m+[m[32m     * @return the current turn.[m
[32m+[m[32m     */[m
[32m+[m[32m    //TODO: should be package-private but PMD won't let it[m
[32m+[m[32m    public static int getCurrentTurn() {[m
[32m+[m[32m        return turnCounter;[m
[32m+[m[32m    }[m
 [m
 }[m
[1mdiff --git a/src/main/java/controller/stagehandler/collisionhandler/CollisionHandlerImpl.java b/src/main/java/controller/stagehandler/collisionhandler/CollisionHandlerImpl.java[m
[1mindex 17d9305..08b42a7 100644[m
[1m--- a/src/main/java/controller/stagehandler/collisionhandler/CollisionHandlerImpl.java[m
[1m+++ b/src/main/java/controller/stagehandler/collisionhandler/CollisionHandlerImpl.java[m
[36m@@ -13,9 +13,11 @@[m [mimport model.entity.CollidableEntity;[m
 import model.entity.EntityID;[m
 import model.entity.EntityID.EntityIDCategory;[m
 import model.ship.EnemyShip;[m
[32m+[m[32mimport model.ship.PlayerShip;[m
 import model.weapon.Weapon.Projectile;[m
 import utilities.Pair;[m
 import utilities.exception.IllegalInitializationException;[m
[32m+[m[32mimport utilities.exception.NotImplementedException;[m
 import utilities.math.Vector2DImpl;[m
 [m
 /**[m
[36m@@ -24,6 +26,7 @@[m [mimport utilities.math.Vector2DImpl;[m
 public class CollisionHandlerImpl implements CollisionHandler {[m
 [m
     private static final Map<EntityID, Collider> COLLIDER_TABLE = new EnumMap<>(EntityID.class);[m
[32m+[m[32m    private static final double COLLISION_TOLLERANCE = 0.01;[m
 [m
     private final Stage stage;[m
     private final Set<Collision> detectedCollisions;[m
[36m@@ -42,7 +45,7 @@[m [mpublic class CollisionHandlerImpl implements CollisionHandler {[m
      */[m
     @Override[m
     public boolean areColliding(final CollidableEntity e1, final CollidableEntity e2) {[m
[31m-        return !e1.equals(e2) && e1.getPosition().distance(e2.getPosition()) < minDistance(e1, e2);[m
[32m+[m[32m        return !e1.equals(e2) && e1.getPosition().distance(e2.getPosition()) < minDistance(e1, e2) - COLLISION_TOLLERANCE;[m
     }[m
 [m
     /**[m
[36m@@ -58,34 +61,52 @@[m [mpublic class CollisionHandlerImpl implements CollisionHandler {[m
             checkCollision(projectile);[m
         }[m
         for (final Collision collision : this.detectedCollisions) {[m
[32m+[m[32m            collide(collision.collidingEntities.getFirst(), collision.collidingEntities.getSecond());[m
[32m+[m[32m            collide(collision.collidingEntities.getSecond(), collision.collidingEntities.getFirst());[m
             reposition(collision.collidingEntities.getFirst(), collision.collidingEntities.getSecond());[m
         }[m
[32m+[m[32m        this.detectedCollisions.clear();[m
     }[m
 [m
     /**[m
      * Check all the collisions that may have occurred within the stage with the specified entity.[m
      * @param entity : the specified entity.[m
      */[m
[31m-    //TODO: optimize collision detection (eliminating duplicates)[m
     private void checkCollision(final CollidableEntity entity) {[m
         if (areColliding(entity, this.stage.player())) {[m
[31m-            COLLIDER_TABLE.get(entity.getID()).collideWithPlayer(entity, this.stage.player());[m
             this.detectedCollisions.add(new Collision(entity, this.stage.player()));[m
         }[m
         for (final EnemyShip enemy : this.stage.enemies()) {[m
             if (areColliding(entity, enemy)) {[m
[31m-                COLLIDER_TABLE.get(entity.getID()).collideWithEnemy(entity, enemy);[m
                 this.detectedCollisions.add(new Collision(entity, enemy));[m
             }[m
         }[m
         for (final Projectile projectile : this.stage.projectiles()) {[m
             if (areColliding(entity, projectile)) {[m
[31m-                COLLIDER_TABLE.get(entity.getID()).collideWithProjectile(entity, projectile);[m
                 this.detectedCollisions.add(new Collision(entity, projectile));[m
             }[m
         }[m
     }[m
 [m
[32m+[m[32m    /**[m
[32m+[m[32m     * Makes the first specified entity be affected by the collision with the second specified entity.[m
[32m+[m[32m     * @param affectedEntity : the first specified entity. This entity will be affected by the collision.[m
[32m+[m[32m     * @param entity : the second specified entity. This entity won't be affected by the collision.[m
[32m+[m[32m     */[m
[32m+[m[32m    private void collide(final CollidableEntity affectedEntity, final CollidableEntity entity) {[m
[32m+[m[32m        if (entity.getID().belongsTo(EntityIDCategory.SPACESHIPS)) {[m
[32m+[m[32m            if (this.stage.isInPlayerFaction(entity)) {[m
[32m+[m[32m                COLLIDER_TABLE.get(affectedEntity.getID()).collideWithPlayer(affectedEntity, (PlayerShip) entity);[m
[32m+[m[32m            } else {[m
[32m+[m[32m                COLLIDER_TABLE.get(affectedEntity.getID()).collideWithEnemy(affectedEntity, (EnemyShip) entity);[m
[32m+[m[32m            }[m
[32m+[m[32m        } else if (entity.getID().belongsTo(EntityIDCategory.PROJECTILES)) {[m
[32m+[m[32m            COLLIDER_TABLE.get(affectedEntity.getID()).collideWithProjectile(affectedEntity, (Projectile) entity);[m
[32m+[m[32m        } else {[m
[32m+[m[32m            throw new NotImplementedException("CollisionHandlerImpl.collide: the ID of specified entity:[" + entity.getID() + "] isn't considered in this method.");[m
[32m+[m[32m        }[m
[32m+[m[32m    }[m
[32m+[m
     /**[m
      * Repositions two entities that are colliding if they are too close.[m
      * @param e1 : the first entity.[m
[36m@@ -95,7 +116,8 @@[m [mpublic class CollisionHandlerImpl implements CollisionHandler {[m
         if (areColliding(e1, e2)) {[m
             final Vector2DImpl distanceVector = new Vector2DImpl(e1.getPosition(), e2.getPosition());[m
             final double collisionDistance = minDistance(e1, e2) - e1.getPosition().distance(e2.getPosition());[m
[31m-            e1.resetPosition(e1.getPosition().translate(distanceVector.multiplyByScalar(-collisionDistance / distanceVector.module()).components()));[m
[32m+[m[32m            e1.resetPosition(e1.getPosition().translate(distanceVector.multiplyByScalar(-collisionDistance / (2 * distanceVector.module())).components()));[m
[32m+[m[32m            e2.resetPosition(e2.getPosition().translate(distanceVector.multiplyByScalar(collisionDistance / (2 * distanceVector.module())).components()));[m
         }[m
     }[m
 [m
[36m@@ -137,6 +159,14 @@[m [mpublic class CollisionHandlerImpl implements CollisionHandler {[m
             this.collidingEntities = new Pair<>(first, second);[m
         }[m
 [m
[32m+[m[32m        /**[m
[32m+[m[32m         * Returns the entities that have collided in this collision.[m
[32m+[m[32m         * @return the entities that have collided in this collision.[m
[32m+[m[32m         */[m
[32m+[m[32m        public Collision getEquivalentCollision() {[m
[32m+[m[32m            return new Collision(collidingEntities.getSecond(), collidingEntities.getFirst());[m
[32m+[m[32m        }[m
[32m+[m
         /*EQUALS-----------------------------------------------------------*/[m
         /**[m
          * {@inheritDoc}[m
[36m@@ -167,7 +197,7 @@[m [mpublic class CollisionHandlerImpl implements CollisionHandler {[m
                 if (other.collidingEntities != null) {[m
                     return false;[m
                 }[m
[31m-            } else if (!collidingEntities.equals(other.collidingEntities)) {[m
[32m+[m[32m            } else if (!(collidingEntities.equals(other.collidingEntities) || collidingEntities.equals(other.getEquivalentCollision().collidingEntities))) {[m
                 return false;[m
             }[m
             return true;[m
[1mdiff --git a/src/main/java/controller/stagehandler/collisionhandler/collider/BasicSpaceShipCollider.java b/src/main/java/controller/stagehandler/collisionhandler/collider/BasicSpaceShipCollider.java[m
[1mindex 8689476..cfdaa1b 100644[m
[1m--- a/src/main/java/controller/stagehandler/collisionhandler/collider/BasicSpaceShipCollider.java[m
[1m+++ b/src/main/java/controller/stagehandler/collisionhandler/collider/BasicSpaceShipCollider.java[m
[36m@@ -3,6 +3,7 @@[m [mpackage controller.stagehandler.collisionhandler.collider;[m
 import model.entity.CollidableEntity;[m
 import model.ship.EnemyShip;[m
 import model.ship.PlayerShip;[m
[32m+[m[32mimport model.ship.SpaceShip;[m
 import model.ship.basic.BasicSpaceShip;[m
 import model.weapon.Weapon.Projectile;[m
 [m
[36m@@ -11,7 +12,7 @@[m [mimport model.weapon.Weapon.Projectile;[m
  */[m
 public class BasicSpaceShipCollider implements Collider {[m
 [m
[31m-    private static final int COLLISION_DAMAGE = 10;[m
[32m+[m[32m    private static final int COLLISION_DAMAGE = 1;[m
     private static final double COLLISION_DECELERATION_FACTOR = 0.1;[m
 [m
     /**[m
[36m@@ -22,7 +23,7 @@[m [mpublic class BasicSpaceShipCollider implements Collider {[m
      */[m
     @Override[m
     public void collideWithPlayer(final CollidableEntity entity, final PlayerShip player) {[m
[31m-        collideWithSpaceShip((BasicSpaceShip) entity);[m
[32m+[m[32m        collideWithSpaceShip((BasicSpaceShip) entity, player);[m
     }[m
 [m
     /**[m
[36m@@ -33,7 +34,7 @@[m [mpublic class BasicSpaceShipCollider implements Collider {[m
      */[m
     @Override[m
     public void collideWithEnemy(final CollidableEntity entity, final EnemyShip enemy) {[m
[31m-        collideWithSpaceShip((BasicSpaceShip) entity);[m
[32m+[m[32m        collideWithSpaceShip((BasicSpaceShip) entity, enemy);[m
     }[m
 [m
     /**[m
[36m@@ -52,18 +53,21 @@[m [mpublic class BasicSpaceShipCollider implements Collider {[m
      * spaceship happened.[m
      * @param spaceship : the specified spaceship.[m
      */[m
[31m-    private void collideWithSpaceShip(final BasicSpaceShip spaceship) {[m
[31m-        spaceship.receiveDamage((int) (COLLISION_DAMAGE * getSpeedPercentage(spaceship)));[m
[32m+[m[32m    private void collideWithSpaceShip(final BasicSpaceShip collidingSpaceship, final SpaceShip spaceship) {[m
[32m+[m[32m        spaceship.receiveDamage(COLLISION_DAMAGE * getCollisionDamageFactor(collidingSpaceship, spaceship));[m
[32m+[m[32m        /*TODO DEBUG */ System.out.println("Health: " + collidingSpaceship.getHealth());[m
         spaceship.resetSpeed(spaceship.getSpeed().multiplyByScalar(1 - COLLISION_DECELERATION_FACTOR));[m
     }[m
 [m
     /**[m
[31m-     * Returns how fast the specified spaceship is moving in relation to its maximum speed.[m
[31m-     * @param spaceShip : the specified spaceship.[m
[31m-     * @return how fast the specified spaceship is moving in relation to its maximum speed.[m
[32m+[m[32m     * Returns how much of the base collision damage will be taken by the affected spaceship during the collision with the[m
[32m+[m[32m     * second specified ship. This factor considers the sum of their speed divided by the maximum speed of the affected spaceship.[m
[32m+[m[32m     * @param affectedSpaceship : the affected spaceship.[m
[32m+[m[32m     * @param spaceship : the second specified spaceship.[m
[32m+[m[32m     * @return the collision damage factor of the collision between the two spaceships.[m
      */[m
[31m-    private double getSpeedPercentage(final BasicSpaceShip spaceShip) {[m
[31m-        return spaceShip.getSpeed().module() / spaceShip.getMaxSpeed();[m
[32m+[m[32m    private double getCollisionDamageFactor(final BasicSpaceShip affectedSpaceship, final SpaceShip spaceship) {[m
[32m+[m[32m        return (affectedSpaceship.getSpeed().module() + spaceship.getSpeed().module()) / affectedSpaceship.getMaxSpeed();[m
     }[m
 [m
 }[m
[1mdiff --git a/src/main/java/model/Stage.java b/src/main/java/model/Stage.java[m
[1mindex 660e79b..f314bbe 100644[m
[1m--- a/src/main/java/model/Stage.java[m
[1m+++ b/src/main/java/model/Stage.java[m
[36m@@ -1,6 +1,7 @@[m
 package model;[m
 [m
 import java.util.Collection;[m
[32m+[m
 import model.ship.EnemyShip;[m
 import model.ship.PlayerShip;[m
 import model.weapon.Weapon.Projectile;[m
[1mdiff --git a/src/main/java/model/StageImpl.java b/src/main/java/model/StageImpl.java[m
[1mindex f82471d..88f42c8 100644[m
[1m--- a/src/main/java/model/StageImpl.java[m
[1m+++ b/src/main/java/model/StageImpl.java[m
[36m@@ -2,6 +2,7 @@[m [mpackage model;[m
 [m
 import java.util.ArrayList;[m
 import java.util.Collection;[m
[32m+[m
 import model.ship.EnemyShip;[m
 import model.ship.PlayerShip;[m
 import model.weapon.Weapon.Projectile;[m
[1mdiff --git a/src/main/java/model/ship/SpaceShip.java b/src/main/java/model/ship/SpaceShip.java[m
[1mindex db3a8c1..6d0895f 100644[m
[1m--- a/src/main/java/model/ship/SpaceShip.java[m
[1m+++ b/src/main/java/model/ship/SpaceShip.java[m
[36m@@ -22,13 +22,13 @@[m [mpublic interface SpaceShip extends MovingEntity, ConditionalEntity {[m
      * possibly other ship properties.[m
      * @param damage : damage taken by this ship[m
      */[m
[31m-    void receiveDamage(int damage);[m
[32m+[m[32m    void receiveDamage(double damage);[m
     /**[m
      * Increases the health of this ship according to the healing received[m
      * and possibly other ship properties.[m
      * @param healthHealed : the amount of health to be restored[m
      */[m
[31m-    default void repairSelf(int healthHealed) {[m
[32m+[m[32m    default void repairSelf(double healthHealed) {[m
         receiveDamage(-healthHealed);[m
     }[m
 [m
[1mdiff --git a/src/main/java/model/ship/basic/BasicSpaceShip.java b/src/main/java/model/ship/basic/BasicSpaceShip.java[m
[1mindex f4fb82d..9b44096 100644[m
[1m--- a/src/main/java/model/ship/basic/BasicSpaceShip.java[m
[1m+++ b/src/main/java/model/ship/basic/BasicSpaceShip.java[m
[36m@@ -26,7 +26,7 @@[m [mpublic interface BasicSpaceShip extends SpaceShip {[m
      * Returns the amount of health remained to this ship.[m
      * @return the amount of health remained to this ship.[m
      */[m
[31m-    int getHealth();[m
[32m+[m[32m    double getHealth();[m
 [m
     /**[m
      * Returns the maximum amount of speed reachable by this ship.[m
[1mdiff --git a/src/main/java/model/ship/basic/BasicSpaceShipFactory.java b/src/main/java/model/ship/basic/BasicSpaceShipFactory.java[m
[1mindex 379a33e..57b1470 100644[m
[1m--- a/src/main/java/model/ship/basic/BasicSpaceShipFactory.java[m
[1m+++ b/src/main/java/model/ship/basic/BasicSpaceShipFactory.java[m
[36m@@ -64,7 +64,7 @@[m [mpublic class BasicSpaceShipFactory {[m
                 Set.<BasicEnemyShipTemplate>of([m
 [m
                         /*BasicEnemyShipTemplate(modelID, maxHealth, maxSpeed, maxAcceleration, maxAngularSpeed, radius, drag, weapons, scorepointValue)*/[m
[31m-                        new BasicEnemyShipTemplate(EntityID.SPACESHIP_BASIC, 30, 10, 3, Math.PI / 18, 2, 0.1, List.of(new BasicWeapon()), 100)[m
[32m+[m[32m                        new BasicEnemyShipTemplate(EntityID.SPACESHIP_BASIC, 100, 0.5, 0.05, Math.PI / 50, 2, 0.04, List.of(new BasicWeapon()), 100)[m
 [m
                         /*------------------------------------------------------------------------------------------------------------------------------*/[m
 [m
[36m@@ -79,7 +79,7 @@[m [mpublic class BasicSpaceShipFactory {[m
                 Set.<BasicSpaceShipTemplate>of([m
 [m
                         /*BasicSpaceShipTemplate(modelID, maxHealth, maxSpeed, maxAcceleration, maxAngularSpeed, radius, drag, weapons)*/[m
[31m-                        new BasicSpaceShipTemplate(EntityID.SPACESHIP_BASIC, 100, 10, 3, Math.PI / 18, 2, 0.1, List.of(new BasicWeapon()))[m
[32m+[m[32m                        new BasicSpaceShipTemplate(EntityID.SPACESHIP_BASIC, 1000, 2, 0.05, Math.PI / 50, 2, 0.04, List.of(new BasicWeapon()))[m
 [m
                         /*---------------------------------------------------------------------------*/[m
 [m
[1mdiff --git a/src/main/java/model/ship/basic/BasicSpaceShipImpl.java b/src/main/java/model/ship/basic/BasicSpaceShipImpl.java[m
[1mindex da00134..6b46770 100644[m
[1m--- a/src/main/java/model/ship/basic/BasicSpaceShipImpl.java[m
[1m+++ b/src/main/java/model/ship/basic/BasicSpaceShipImpl.java[m
[36m@@ -19,9 +19,9 @@[m [mimport utilities.math.Vector2DImpl;[m
 class BasicSpaceShipImpl extends MovingEntityImpl implements BasicSpaceShip {[m
 [m
     private static final BasicSpaceShipTemplate DEFAULT_MODEL = new BasicSpaceShipTemplate(EntityID.SPACESHIP_BASIC, 0, 0, 0, 0, 0, 0D, Collections.emptyList());[m
[31m-[m
[32m+[m[32m    private static final double MOVEMENT_TOLLERANCE = 0.001;[m
     private final BasicSpaceShipTemplate shipModel;[m
[31m-    private int health;[m
[32m+[m[32m    private double health;[m
 [m
     BasicSpaceShipImpl(final Point2D position, final double radiantAngle, final Vector2D speed) {[m
         this(position, radiantAngle, speed, DEFAULT_MODEL);[m
[36m@@ -30,6 +30,7 @@[m [mclass BasicSpaceShipImpl extends MovingEntityImpl implements BasicSpaceShip {[m
                           final BasicSpaceShipTemplate model) {[m
         super(position, model.radius, radiantAngle, speed);[m
         this.shipModel = model;[m
[32m+[m[32m        this.health = this.shipModel.maxHealth;[m
     }[m
 [m
     /**[m
[36m@@ -47,8 +48,7 @@[m [mclass BasicSpaceShipImpl extends MovingEntityImpl implements BasicSpaceShip {[m
      */[m
     @Override[m
     public void rotateAnticlockwise(final double angle) {[m
[31m-        /*TODO: give some tollerance for double comparison */[m
[31m-        if (angle > this.getMaxAngularSpeed() /**/ + 1) {[m
[32m+[m[32m        if (angle > this.getMaxAngularSpeed() + MOVEMENT_TOLLERANCE) {[m
             throw new IllegalArgumentException("The ship [" + this.getID() + "] cannot rotate this fast.");[m
         }[m
         super.rotateAnticlockwise(angle);[m
[36m@@ -60,8 +60,7 @@[m [mclass BasicSpaceShipImpl extends MovingEntityImpl implements BasicSpaceShip {[m
      */[m
     @Override[m
     public void accelerate(final Vector2D acceleration) {[m
[31m-        /*TODO: give some tollerance for double comparison */[m
[31m-        if (acceleration.module() > this.getMaxAcceleration() /**/ + 1) {[m
[32m+[m[32m        if (acceleration.module() > this.getMaxAcceleration() + MOVEMENT_TOLLERANCE) {[m
             throw new IllegalArgumentException("The ship [" + this.getID() + "] cannot accelerate this fast.");[m
         }[m
         super.accelerate(acceleration);[m
[36m@@ -74,7 +73,7 @@[m [mclass BasicSpaceShipImpl extends MovingEntityImpl implements BasicSpaceShip {[m
      */[m
     @Override[m
     public boolean is() {[m
[31m-        return this.health <= 0;[m
[32m+[m[32m        return this.health > 0;[m
     }[m
 [m
     /**[m
[36m@@ -84,7 +83,7 @@[m [mclass BasicSpaceShipImpl extends MovingEntityImpl implements BasicSpaceShip {[m
      */[m
     @Override[m
     public void decelerateByDrag() {[m
[31m-        this.decelerate(this.getSpeed().multiplyByScalar(1 - this.getDrag()));[m
[32m+[m[32m        this.resetSpeed(this.getSpeed().multiplyByScalar(1 - this.getDrag()));[m
         this.capSpeed();[m
     }[m
 [m
[36m@@ -93,7 +92,7 @@[m [mclass BasicSpaceShipImpl extends MovingEntityImpl implements BasicSpaceShip {[m
      * For a BasicSpaceShip, reduces its health by the amount of damage received.[m
      */[m
     @Override[m
[31m-    public void receiveDamage(final int damage) {[m
[32m+[m[32m    public void receiveDamage(final double damage) {[m
         this.health -= damage;[m
     }[m
 [m
[36m@@ -117,7 +116,7 @@[m [mclass BasicSpaceShipImpl extends MovingEntityImpl implements BasicSpaceShip {[m
      * {@inheritDoc}[m
      */[m
     @Override[m
[31m-    public int getHealth() {[m
[32m+[m[32m    public double getHealth() {[m
         return health;[m
     }[m
 [m
[1mdiff --git a/src/main/java/model/weapon/BasicWeapon.java b/src/main/java/model/weapon/BasicWeapon.java[m
[1mindex b84a618..df25c03 100644[m
[1m--- a/src/main/java/model/weapon/BasicWeapon.java[m
[1m+++ b/src/main/java/model/weapon/BasicWeapon.java[m
[36m@@ -15,7 +15,7 @@[m [mimport utilities.math.Vector2DImpl;[m
 public class BasicWeapon implements Weapon {[m
 [m
     private static final int DEFAULT_RATE_OF_FIRE = 100;[m
[31m-    private static final StandardProjectileTemplate PROJECTILE_TEMPLATE = new StandardProjectileTemplate(20, 10, 10);[m
[32m+[m[32m    private static final StandardProjectileTemplate PROJECTILE_TEMPLATE = new StandardProjectileTemplate(3, 0.4, 30);[m
     private final int rateOfFire;[m
 [m
     public BasicWeapon() {[m
[1mdiff --git a/src/main/java/utilities/Pair.java b/src/main/java/utilities/Pair.java[m
[1mindex d8f571d..025f3d0 100644[m
[1m--- a/src/main/java/utilities/Pair.java[m
[1m+++ b/src/main/java/utilities/Pair.java[m
[36m@@ -31,6 +31,14 @@[m [mpublic class Pair<X, Y> {[m
         return this.second;[m
     }[m
 [m
[32m+[m[32m    /**[m
[32m+[m[32m     * Returns the inverted pair of this pair.[m
[32m+[m[32m     * @return the inverted pair of this pair.[m
[32m+[m[32m     */[m
[32m+[m[32m    public Pair<Y, X> getInverted() {[m
[32m+[m[32m        return new Pair<Y, X>(this.getSecond(), this.getFirst());[m
[32m+[m[32m    }[m
[32m+[m
     /*EQUALS-----------------------------------------------------------*/[m
     /**[m
      * {@inheritDoc}[m
