package controller.stagehandler;

import controller.leaderboardhandler.LeaderboardHandlerImpl;

/**
 * 
 * @author Ruben
 *
 */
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
	 * Increases the total player's score by the value score.
	 * @param score
	 */
	@Override
	public void increment (final int score) {
		this.totalScore += score;
	}
	
	/**
	 * Increases the number of beaten levels by the player by 1.
	 */
	@Override
	public void progress () {
		this.levelBeaten++;
	}
	
	/**
	 * Set the name of the player to the one given by the value name.
	 * @param name
	 */
	@Override
	public void name (final String name) {
		this.name = name;
	}
	
	/**
	 * Try to save the result in the leaderboard. If the score isn't in the top ten 
	 * scores ever it will not be saved.
	 */
	@Override
	public void saveScore() {
		this.leaderboard.save(this.totalScore, this.levelBeaten, this.name);
	}
}
