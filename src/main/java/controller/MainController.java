package controller;

import java.util.concurrent.Semaphore;

import controller.leaderboardhandler.LeaderboardHandlerImpl;
import controller.stagehandler.StageHandlerImpl;
import controller.stagehandler.Time;
import model.entity.EntityID;
import view.View;

public class MainController implements Controller {

    private View boundView;
    private StageAgent stageAgent;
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
        stageAgent = new StageAgent(this.boundView, playerName, modelID);
        stageAgent.start();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isPaused() {
        return this.stageAgent.isPaused;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void pauseGame() {
        this.stageAgent.pauseGame();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void resumeGame() {
        this.stageAgent.resumeGame();
    }

    /**
     * @throws IllegalStateException : if the controller hasn't been initialized yet.
     */
    private void checkInizialization() {
        if (!this.isInitialized) {
            throw new IllegalStateException("The controller hasn't been initialized yet.");
        }
    }

    private class StageAgent extends Thread {

        private final StageHandlerImpl stageHandler;
        private final Semaphore resumeSignal;
        private volatile boolean isPaused;

        StageAgent(final View view, final String playerName, final EntityID modelID) {
            this.stageHandler = new StageHandlerImpl(view, playerName, modelID);
            this.resumeSignal = new Semaphore(0);
            this.isPaused = false;
        }

        @Override
        public void run() {
            while (!stageHandler.isGameOver()) {
                stageHandler.nextTurn();
                try {
                    Thread.sleep(Time.MS_TIME_FRAME);
                } catch (InterruptedException e) {
                    System.out.println("MainController.StageAgent was interrupted during sleep:" + e.getMessage());
                    System.exit(1);
                }
                while (this.isPaused) {
                    try {
                        resumeSignal.acquire();
                    } catch (InterruptedException e) {
                        System.out.println("MainController.StageAgent was interrupted during wait:" + e.getMessage());
                        System.exit(1);
                    }
                }
            }
            new LeaderboardHandlerImpl().save(stageHandler.getFinalScore());
        }

        private void pauseGame() {
            this.isPaused = true;
        }
        private void resumeGame() {
            this.isPaused = false;
            this.resumeSignal.release();
        }
    }

}
