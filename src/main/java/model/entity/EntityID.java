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

    /**
     * Throw an IllegalArgumentException if an EntityID doesn't refers to a spaceship.
     * @param modelID : the EntityID which needs to be checked
     * @return the checked EntityID, if it refers to a spaceship.
     */
    public static EntityID requireSpaceShipID(final EntityID modelID) {
        if (modelID.belongsToSpaceShip()) {
            return modelID;
        } else {
            throw new IllegalArgumentException("The EntityID [" + modelID + "] doesn't refers to a spaceship.");
        }
    }
}
