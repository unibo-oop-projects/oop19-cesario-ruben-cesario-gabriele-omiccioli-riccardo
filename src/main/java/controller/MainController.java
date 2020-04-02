package controller;

import controller.leaderboardhandler.LeaderboardHandlerImpl;
import controller.stagehandler.StageHandlerImpl;
import controller.stagehandler.Time;
import model.entity.EntityID;
import view.View;

public class MainController implements Controller {

    private View boundView;
    private boolean isInitialized;
    private StageAgent stageAgent;
    private final Object resumeSignal = new Object();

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
    public synchronized void pauseGame() {
        this.stageAgent.pauseGame();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public synchronized void resumeGame() {
        this.stageAgent.resumeGame();
        this.resumeSignal.notify();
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

        private StageHandlerImpl stageHandler;
        private volatile boolean isPaused;

        StageAgent(final View view, final String playerName, final EntityID modelID) {
            this.stageHandler = new StageHandlerImpl(view, playerName, modelID);
            this.isPaused = false;
        }

        @Override
        public void run() {
            while (!stageHandler.isGameOver()) {
                while (!this.isPaused) {
                    stageHandler.nextTurn();
                    try {
                        Thread.sleep(Time.TIME_FRAME);
                    } catch (InterruptedException e) {
                        System.out.println("MainController.StageAgent was interrupted during sleep:" + e.getMessage());
                        System.exit(1);
                    }
                }
                try {
                    resumeSignal.wait();
                } catch (InterruptedException e) {
                    System.out.println("MainController.StageAgent was interrupted during wait:" + e.getMessage());
                    System.exit(1);
                }
            }
            new LeaderboardHandlerImpl().save(stageHandler.getFinalScore());
        }

        private void pauseGame() {
            this.isPaused = true;
        }
        private void resumeGame() {
            this.isPaused = false;
        }
    }

}
