package controller.stagehandler.score;

import controller.leaderboardhandler.LeaderboardHandlerImpl;

public class ScoreHandlerImpl implements ScoreHandler {

    private final LeaderboardHandlerImpl leaderboard;
    private int totalScore;
    private int levelBeaten;
    private String name;

    public ScoreHandlerImpl() {
        this.leaderboard = new LeaderboardHandlerImpl();
        this.totalScore = 0;
        this.levelBeaten = 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void increment(final int score) {
        this.totalScore += score;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void progress() {
        this.levelBeaten++;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void name(final String name) {
        this.name = name;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void saveScore() {
        this.leaderboard.save(this.totalScore, this.levelBeaten, this.name);
    }
}
