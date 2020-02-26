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
    
}
