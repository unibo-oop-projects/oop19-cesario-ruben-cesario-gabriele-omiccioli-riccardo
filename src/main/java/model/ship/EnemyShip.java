package model.ship;

/**
 *  Models an enemy ship: a SpaceShip of a certain type and behaviour
 *  (dependent on an identifier) and which will grant a certain amount of
 *  score points upon destruction.
 */
public interface EnemyShip extends SpaceShip {

    /**
     * Returns the identifier of this ship.
     * @return the identifier of this ship.
     */
    public EnemyShipID getId();
    
    /**
     * Returns the amount of points this ship will grant upon destruction.
     * @return the amount of points this ship will grant upon destruction.
     */
    public int getScorePoints();
    
    /*CLASS SETTERS & GETTERS------------------------------------------------
	public int getScoreValue();
	public void setScoreValue();
	
	public EnemyShipID getId();
	-------------------------------------------------------------------------*/
    
    /**
     *  Enumeration of the existing enemy types.
     */
    public enum EnemyShipID {
        DEFAULT;
    }

}
