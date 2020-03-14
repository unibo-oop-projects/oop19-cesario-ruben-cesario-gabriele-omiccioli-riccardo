package model.ship;

import utilities.Point2D;
import utilities.Vector2D;

public class BasicPlayerShip extends BasicSpaceShip implements PlayerShip {

    private final PlayerScore playerScore;

    public BasicPlayerShip(final Point2D position, final double radiantAngle, final Vector2D speed) {
        super(position, radiantAngle, speed);
        playerScore = new PlayerScore();
    }

    public BasicPlayerShip(final Point2D position, final double radiantAngle, final Vector2D speed, 
                           final BasicSpaceShipTemplate model, final String playerName) {
        super(position, radiantAngle, speed, model);
        playerScore = new PlayerScore(playerName);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void addToScore(final int scorePoints) {
        this.playerScore.setTotalScore(this.playerScore.getTotalScore() + scorePoints);
    }

    //TODO: change PlayerShip to handle better playerscore (playerscore.levelBeaten) | improve PlayerScore to handle better operations with it (?)

}
