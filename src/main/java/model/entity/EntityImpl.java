package model.entity;

import utilities.Point2D;
import view.sprite.Sprite;

public class EntityImpl implements Entity {

    /* TODO: private static final Sprite DEFAULT_SPRITE = ... 
     *       private static final Point DEFAULT_POSITION = ... */

    private Point2D position;
    private Sprite sprite;

    /* TODO:
    public EntityImpl() {
        this(DEFAULT_POSITION, DEFAULT_SPRITE);
    }*/ 
    public EntityImpl(final Point2D position, final Sprite sprite) {
        this.position = position;
        this.sprite = sprite;
    }

    @Override
    public final void resetPosition(final Point2D newPosition) {
        this.position = newPosition;
    }

    @Override
    public final Sprite getSprite() {
        return this.sprite;
    }

    /*SETTERS & GETTERS------------------------------------------------*/
    /**
     * Returns the position of this entity.
     * @return the position of this entity.
     */
    public Point2D getPosition() {
        return position;
    }

    /**
     * Changes the sprite of this entity into a new sprite.
     * @param newSprite : the sprite which will replace the sprite of this entity.
     */
    public void setSprite(final Sprite newSprite) {
        this.sprite = newSprite;
    }
    /*-----------------------------------------------------------------*/

    /*EQUALS & TOSTRING------------------------------------------------*/
    /**
     * {@inheritDoc}
     */
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((position == null) ? 0 : position.hashCode());
        result = prime * result + ((sprite == null) ? 0 : sprite.hashCode());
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
        final EntityImpl other = (EntityImpl) obj;
        if (position == null) {
            if (other.position != null) {
                return false;
            }
        } else if (!position.equals(other.position)) {
            return false;
        }
        if (sprite == null) {
            if (other.sprite != null) {
                return false;
            }
        } else if (!sprite.equals(other.sprite)) {
            return false;
        }
        return true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return "EntityImpl [position=" + position + ", sprite=" + sprite + "]";
    }
    /*-----------------------------------------------------------------*/
}
