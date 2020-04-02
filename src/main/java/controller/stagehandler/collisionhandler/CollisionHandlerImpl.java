package controller.stagehandler.collisionhandler;

import java.util.EnumMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import controller.stagehandler.collisionhandler.collider.BasicSpaceShipCollider;
import controller.stagehandler.collisionhandler.collider.Collider;
import controller.stagehandler.collisionhandler.collider.StandardProjectileCollider;
import model.Stage;
import model.entity.CollidableEntity;
import model.entity.EntityID;
import model.entity.EntityID.EntityIDCategory;
import model.ship.EnemyShip;
import model.weapon.Weapon.Projectile;
import utilities.Pair;
import utilities.exception.IllegalInitializationException;
import utilities.math.Vector2DImpl;

/**
 * A basic implementation of CollisionHandler.
 */
public class CollisionHandlerImpl implements CollisionHandler {

    private static final Map<EntityID, Collider> COLLIDER_TABLE = new EnumMap<>(EntityID.class);

    private final Stage stage;
    private final Set<Collision> detectedCollisions;

    static {
        initializeData();
    };

    public CollisionHandlerImpl(final Stage stage) {
        this.stage = stage;
        this.detectedCollisions = new HashSet<>();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean areColliding(final CollidableEntity e1, final CollidableEntity e2) {
        return !e1.equals(e2) && e1.getPosition().distance(e2.getPosition()) < minDistance(e1, e2);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void checkCollisions() {
        checkCollision(this.stage.player());
        for (final EnemyShip enemy : this.stage.enemies()) {
            checkCollision(enemy);
        }
        for (final Projectile projectile : this.stage.projectiles()) {
            checkCollision(projectile);
        }
        for (final Collision collision : this.detectedCollisions) {
            reposition(collision.collidingEntities.getFirst(), collision.collidingEntities.getSecond());
        }
    }

    /**
     * Check all the collisions that may have occurred within the stage with the specified entity.
     * @param entity : the specified entity.
     */
    //TODO: optimize collision detection (eliminating duplicates)
    private void checkCollision(final CollidableEntity entity) {
        if (areColliding(entity, this.stage.player())) {
            COLLIDER_TABLE.get(entity.getID()).collideWithPlayer(entity, this.stage.player());
            this.detectedCollisions.add(new Collision(entity, this.stage.player()));
        }
        for (final EnemyShip enemy : this.stage.enemies()) {
            if (areColliding(entity, enemy)) {
                COLLIDER_TABLE.get(entity.getID()).collideWithEnemy(entity, enemy);
                this.detectedCollisions.add(new Collision(entity, enemy));
            }
        }
        for (final Projectile projectile : this.stage.projectiles()) {
            if (areColliding(entity, projectile)) {
                COLLIDER_TABLE.get(entity.getID()).collideWithProjectile(entity, projectile);
                this.detectedCollisions.add(new Collision(entity, projectile));
            }
        }
    }

    /**
     * Repositions two entities that are colliding if they are too close.
     * @param e1 : the first entity.
     * @param e2 : the second entity.
     */
    private void reposition(final CollidableEntity e1, final CollidableEntity e2) {
        if (areColliding(e1, e2)) {
            final Vector2DImpl distanceVector = new Vector2DImpl(e1.getPosition(), e2.getPosition());
            final double collisionDistance = minDistance(e1, e2) - e1.getPosition().distance(e2.getPosition());
            e1.resetPosition(e1.getPosition().translate(distanceVector.multiplyByScalar(-collisionDistance / distanceVector.module()).components()));
        }
    }

    /**
     * Returns the minimum distance between two CollidableEntity.
     * @param e1 : the first CollidableEntity.
     * @param e2 : the second CollidableEntity.
     * @return the minimum distance between two CollidableEntity.
     */
    private double minDistance(final CollidableEntity e1, final CollidableEntity e2) {
        return e1.getRadialHitbox() + e2.getRadialHitbox();
    }

    /**
     * Initialises the table that maps each EntityID to their collider.
     */
    //TODO: @SuppressWarnings("checkstyle:magicnumber"), maybe modifying .checkstyle
    private static void initializeData() {
        COLLIDER_TABLE.putAll(Map.ofEntries(
                    Map.entry(EntityID.SPACESHIP_BASIC, new BasicSpaceShipCollider()),
                    Map.entry(EntityID.PROJECTILE_STANDARD, new StandardProjectileCollider())
        ));
        if (!COLLIDER_TABLE.keySet().containsAll(EntityIDCategory.getEntityIDs(EntityIDCategory.SPACESHIPS))) {
            throw new IllegalInitializationException("CollisionHandlerImpl.initializeData: the collider table doesn't have a key for each possible spaceship.");
        }
        if (!COLLIDER_TABLE.keySet().containsAll(EntityIDCategory.getEntityIDs(EntityIDCategory.PROJECTILES))) {
            throw new IllegalInitializationException("CollisionHandlerImpl.initializeData: the collider table doesn't have a key for each possible projectile.");
        }
    }

    /**
     * Models a collision between two CollidableEntity.
     */
    private static class Collision {

        private final Pair<CollidableEntity, CollidableEntity> collidingEntities;

        Collision(final CollidableEntity first, final CollidableEntity second) {
            this.collidingEntities = new Pair<>(first, second);
        }

        /*EQUALS-----------------------------------------------------------*/
        /**
         * {@inheritDoc}
         */
        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = prime * result + ((collidingEntities == null) ? 0 : collidingEntities.hashCode());
            return result;
        }
        /**
         * {@inheritDoc}
         */
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            if (getClass() != obj.getClass()) {
                return false;
            }
            final Collision other = (Collision) obj;
            if (collidingEntities == null) {
                if (other.collidingEntities != null) {
                    return false;
                }
            } else if (!collidingEntities.equals(other.collidingEntities)) {
                return false;
            }
            return true;
        }
        /*------------------------------------------------------------------*/
    }

}
