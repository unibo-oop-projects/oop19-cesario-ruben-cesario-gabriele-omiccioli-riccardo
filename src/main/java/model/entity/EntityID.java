package model.entity;

/**
 * Models an identifier for an entity, describing the category
 * this entity belongs to.
 */
public enum EntityID {

    /**
     * Identifies an entity by default, it refers to an entity with no
     * particular properties.
     */
    DEFAULT_ENTITY,

    /**
     * Identifies an entity belonging to the BasicSpaceShip category.
     */
    SPACESHIP_BASIC,

    /**
     * Identifies an entity belonging to the StandardProjectile category.
     */
    PROJECTILE_STANDARD;

    /**
     * Returns true if this EntityID identifies a spaceship. 
     * @return true if this EntityID identifies a spaceship; false otherwise.
     */
    public boolean belongsToSpaceShip() {
        return this.equals(SPACESHIP_BASIC);
    }
}
