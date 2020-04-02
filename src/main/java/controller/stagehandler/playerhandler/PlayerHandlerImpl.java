package controller.stagehandler.playerhandler;

import java.util.EnumMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import model.ship.PlayerShip;
import model.ship.basic.BasicPlayerShip;

public class PlayerHandlerImpl implements PlayerHandler {

    private final Map<PlayerAction, Boolean> keys = new EnumMap<>(PlayerAction.class);
    private final BasicPlayerShip player;

    public PlayerHandlerImpl(final PlayerShip player) {
        this.player = (BasicPlayerShip) player;
        this.keys.putAll(Stream.of(PlayerAction.values())
                .map(value -> Map.<PlayerAction, Boolean>entry(value, false))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void activate(final PlayerAction key) {
        this.keys.replace(key, true);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deactivate(final PlayerAction key) {
        this.keys.replace(key, true);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void computeAction() {
        this.keys.forEach((key, isActive) -> {
            if (isActive) {
                switch (key) {
                case ACCELERATE:
                    moveUp();
                case DECELERATE:
                    moveDown();
                case ROTATE_ANTICLOCKWISE:
                    rotateAnticlockwise();
                case ROTATE_CLOCKWISE:
                    rotateClockwise();
                case SHOOT:
                    shoot();
                default:
                    break;
                }
            }
        });
    }

    /**
     * Add the score passed to the actual player score.
     * @param scorePoint
     */
    public void addScore(final int scorePoint) {
        this.player.getPlayerScore().addScorePoints(scorePoint);
    }

    /**
     *  Increment levels beaten by the player. 
     */
    public void beatLevel() {
        this.player.getPlayerScore().incrementLevelBeaten();
    }

    private void shoot() {
        this.player.getWeapons().forEach(weapon -> weapon.shoot(this.player.getSpeed().components(), this.player.getRotation()));
    }

    private void rotateClockwise() {
        this.player.rotateClockwise(this.player.getMaxAngularSpeed());
    }

    private void rotateAnticlockwise() {
        this.player.rotateAnticlockwise(this.player.getMaxAngularSpeed());
    }

    private void moveDown() {
        this.player.decelerate(this.player.getSpeed().multiplyByScalar(this.player.getMaxAcceleration() / this.player.getRotation()));
    }

    private void moveUp() {
        this.player.accelerate(this.player.getSpeed().multiplyByScalar(this.player.getMaxAcceleration() / this.player.getRotation()));
    }

}
