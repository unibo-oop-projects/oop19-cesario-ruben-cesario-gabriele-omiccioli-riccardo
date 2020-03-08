package model.entity;

import utilities.Point2D;
import utilities.Point2DImpl;
import view.sprite.Sprite;
import view.sprite.SpriteImpl;

public class EntityImpl implements Entity {

    private static final Sprite DEFAULT_SPRITE = new SpriteImpl(null); 
    private static final Point2D DEFAULT_POSITION = new Point2DImpl(0, 0);

    private Sprite sprite;
    private Point2D position;

    public EntityImpl() {
        this(DEFAULT_SPRITE, DEFAULT_POSITION);
    }

    public EntityImpl(final Sprite sprite, final Point2D position) {
        this.sprite = sprite;
        this.position = position;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Sprite getSprite() {
        return this.sprite;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void resetPosition(final Point2D newPosition) {
        this.position = newPosition;
    }

    /*SETTERS & GETTERS------------------------------------------------*/
    /**
     * Changes the sprite of this entity into a new sprite.
     * @param newSprite : the sprite which will replace the sprite of this entity.
     */
    public void setSprite(final Sprite newSprite) {
        this.sprite = newSprite;
    }

    /**
     * Returns the position of this entity.
     * @return the position of this entity.
     */
    public Point2D getPosition() {
        return position;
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
