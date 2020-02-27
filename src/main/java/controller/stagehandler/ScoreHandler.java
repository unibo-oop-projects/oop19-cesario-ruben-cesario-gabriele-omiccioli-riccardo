package controller.stagehandler;

/**
 * 
 * @author Ruben
 *
 */
public interface ScoreHandler {

	/**
	 * Increases the total player's score by the value score.
	 * @param score
	 */
	void increment(int score);

	/**
	 * Increases the number of beaten levels by the player by 1.
	 */
	void progress();

	/**
	 * Set the name of the player to the one given by the value name.
	 * @param name
	 */
	void name(String name);

	/**
	 * Try to save the result in the leaderboard. If the score isn't in the top ten 
     * scores ever it will not be saved.
	 */
	void saveScore();

}