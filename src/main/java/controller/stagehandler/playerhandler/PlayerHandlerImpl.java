package controller.stagehandler.playerhandler;

import java.util.EnumMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import model.ship.PlayerShip;
import model.ship.basic.BasicPlayerShip;
import utilities.math.Vector2DImpl;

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
        this.keys.replace(key, false);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void computeAction() {
        this.keys.forEach((key, isActive) -> {
            System.out.println("KEY: "+ key + "      isActive: " + isActive); //TODO debug
            if (isActive) {
                switch (key) {
                case ACCELERATE:
                    moveUp();
                    System.out.println("Accelero");
                    break;
                case DECELERATE:
                    moveDown();
                    System.out.println("Decelero");
                    break;
                case ROTATE_ANTICLOCKWISE:
                    rotateAnticlockwise();
                    System.out.println("Giro in antiorario - S");
                    break;
                case ROTATE_CLOCKWISE:
                    rotateClockwise();
                    System.out.println("Giro in orario - d");
                    break;
                case SHOOT:
                    shoot();
                    System.out.println("Sparo");
                    break;
                default:
                    break;
                }
            }
        });
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void addScore(final int scorePoint) {
        this.player.getPlayerScore().addScorePoints(scorePoint);
    }

    /**
     * {@inheritDoc}
     */
    @Override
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
        this.player.decelerate(new Vector2DImpl(this.player.getMaxAcceleration(), this.player.getRotation()));
    }

    private void moveUp() {
        System.out.println("Speed: " + this.player.getSpeed());
        System.out.println("Acceleration: " + this.player.getSpeed().multiplyByScalar(this.player.getMaxAcceleration() / this.player.getSpeed().module()));
        this.player.accelerate(new Vector2DImpl(this.player.getMaxAcceleration(), this.player.getRotation()));
    }

}
