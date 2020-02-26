package model.entity;

import utilities.Point;
import view.sprite.Sprite;

/**
 *	Models a visible entity, determined by its position and image.
 */
public interface Entity {
	
    /**
     * Changes the position of this entity instantaneously.
     * @param newPosition : the new position of this entity.
     */
    public void resetPosition(Point newPosition);
    
    /**
     * Returns the image associated with this entity.
     * @return the image associated with this entity.
     */
    public Sprite sprite();
    
	/*CLASS SETTERS & GETTERS------------------------------------------------
	public Point getPosition();
	public void setPosition(Point newPosition);
	
	public Sprite getSprite();
	public void setSprite(Sprite newSprite);
	-------------------------------------------------------------------------*/
	
}
