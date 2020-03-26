package controller.stagehandler.playerhandler;

import java.util.EnumMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import model.ship.PlayerShip;

public class PlayerHandlerImpl implements PlayerHandler {

    private Map<Key, Boolean> keys = new EnumMap<>(Key.class);
    private PlayerShip player;

    public PlayerHandlerImpl() {
        this.keys.putAll(Stream.of(Key.values())
                .map(value -> Map.<Key, Boolean>entry(value, false))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void update(final Key key) {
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
        reset();
    }

    private void reset() {
        //this.keys.replaceAll((key, isActive) -> false);
    }

    private void shoot() {
        //this.player.getWeapons().forEach(weapon -> weapon.shoot(this.player.getSpeed().components(), this.player.getRotation()));
    }

    private void rotateClockwise() {
        //this.player.rotateClockwise(this.player.getMaxAngularSpeed());
    }

    private void rotateAnticlockwise() {
        //this.player.rotateAnticlockwise(this.player.getMaxAngularSpeed());
    }

    private void moveDown() {
        //this.player.decelerate(this.player.getSpeed().multiplyByScalar(this.player.getMaxAcceleration() / this.player.getRotation()));
    }

    private void moveUp() {
        //this.player.accelerate(this.player.getSpeed().multiplyByScalar(this.player.getMaxAcceleration() / this.player.getRotation()));
    }
}
