package controller;

import controller.leaderboardhandler.LeaderboardHandler;
import controller.leaderboardhandler.LeaderboardHandlerImpl;
import controller.stagehandler.StageHandlerImpl;
import model.entity.EntityID;
import view.View;

public class MainController implements Controller {

    private View boundView;

    private boolean isInitialized;

    public MainController() {
        this.isInitialized = false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void bindToView(final View view) {
        this.boundView = view;
        this.isInitialized = true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void startStageGame(final String playerName, final EntityID modelID) {
        this.checkInizialization();
        StageHandlerImpl stageHandler = new StageHandlerImpl(this.boundView, playerName, modelID);
        LeaderboardHandler leaderboardHandler = new LeaderboardHandlerImpl();
        stageHandler = new StageHandlerImpl(this.boundView, playerName, modelID);
        while (!stageHandler.isGameOver()) {
            stageHandler.nextTurn();
        }
        //TODO: this.leaderboardHandler.save(this.stageHandler.getFinalScore());
    }

    /**
     * @throws IllegalStateException : if the controller hasn't been initialized yet.
     */
    private void checkInizialization() {
        if (!this.isInitialized) {
            throw new IllegalStateException("The controller hasn't been initialized yet.");
        }
    }
}
