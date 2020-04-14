package controller.stagehandler.opponentbehaviour;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import model.Stage;
import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.ship.basic.BasicEnemyShip;
import model.weapon.Weapon.Projectile;

/**
 * The controller that manages the creation and update of the enemies'
 * AI and the projectiles fired by them.
 * @see OpponentHandler
 */
public class OpponentHandlerImpl implements OpponentHandler {

    private final List<Behaviour> aiList;
    //this is a pointer to the stage
    private static Stage stage;

    public OpponentHandlerImpl(final Stage stage) {
        this.aiList = new ArrayList<>();
        setStage(stage);
    }

    /**
     * Set the stage to the current running stage.
     * @param currentStage
     */
    private static void setStage(final Stage currentStage) {
       stage = currentStage;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void reset() {
        for (final EnemyShip enemy : stage.enemies()) {
            switch (enemy.getID()) {
            case SPACESHIP_BASIC:
            case FIGHTER:
            case JUGGERNAUT:
            case CUTTER:
                this.aiList.add(new BasicOpponentIAImpl((BasicEnemyShip) enemy));
                break;
            default:
                break;
            }
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void invoke() {
        aiList.forEach(ai -> {
            ai.evaluateStrategy();
        });
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void update(final Collection<EnemyShip> deadEnemies) {
        this.aiList.removeIf(ai -> deadEnemies.contains(ai.getEnemy()));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Collection<Projectile> getProjectiles() {
        final Collection<Projectile> projectiles = new ArrayList<>();
        this.aiList.forEach(ia -> projectiles.addAll(ia.getFiredProjectiles()));
        return projectiles;
    }

    protected static PlayerShip getPlayer() {
        return stage.player();
    }
}
