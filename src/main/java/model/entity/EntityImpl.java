package model.entity;

import utilities.Point;
import view.sprite.Sprite;

public class EntityImpl implements Entity {

    /* TODO: private static final Sprite DEFAULT_SPRITE = ... 
     *       private static final Point DEFAULT_POSITION = ... */
    
    private Point position;
    private Sprite sprite;
    
    /* TODO:
    public EntityImpl() {
        this(DEFAULT_POSITION, DEFAULT_SPRITE);
    }*/ 
    public EntityImpl(Point position, Sprite sprite) {
        this.position = position;
        this.sprite = sprite;
    }
    
    @Override
    public void resetPosition(Point newPosition) {
        this.position = newPosition;
    }

    @Override
    public Sprite getSprite() {
        return this.sprite;
    }

    /*SETTERS & GETTERS------------------------------------------------*/
    public Point getPosition() {
        return position;
    }
    
    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }
    /*-----------------------------------------------------------------*/
    
    /*EQUALS & TOSTRING------------------------------------------------*/
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((position == null) ? 0 : position.hashCode());
        result = prime * result + ((sprite == null) ? 0 : sprite.hashCode());
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        EntityImpl other = (EntityImpl) obj;
        if (position == null) {
            if (other.position != null)
                return false;
        } else if (!position.equals(other.position))
            return false;
        if (sprite == null) {
            if (other.sprite != null)
                return false;
        } else if (!sprite.equals(other.sprite))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "EntityImpl [position=" + position + ", sprite=" + sprite + "]";
    }
    /*-----------------------------------------------------------------*/
}
