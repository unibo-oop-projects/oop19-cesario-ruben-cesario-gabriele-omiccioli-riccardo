package model.ship;

/**
 *  Models a player ship: a SpaceShip associated with a certain name
 *  and the progress made within the game, represented by PlayerScore.
 */
public interface PlayerShip extends SpaceShip {

	/**
	 * Adds score points to the player's total score. Other factors may 
	 * apply (es.: difficulty factor...).
	 * @param scorePoints : score points to be added
	 */
	public void addToScore(int scorePoints);
	
	/*CLASS SETTERS & GETTERS------------------------------------------------
	public PlayerScore getScore();
	public void setScore(PlayerScore newScore);
	-------------------------------------------------------------------------*/
	
	/**
	 * The model of the player score: bounds each score to a name 
	 * of some significance.
	 */
	public class PlayerScore {
		
	    private static final String DEFAULT_NAME = "OverGit_Bot";
	    
		private int totalScore;
		private int levelBeaten;
		private String playerName;
		
		public PlayerScore() {
			this(0,0,DEFAULT_NAME);
		}
		public PlayerScore(int totalScore, int levelBeaten, String playerName) {
            this.totalScore = totalScore;
            this.levelBeaten = levelBeaten;
            this.playerName = playerName;
        }

		/*SETTERS & GETTERS------------------------------------------------*/
		public int getTotalScore() {
			return totalScore;
		}
		public void setTotalScore(int totalScore) {
			this.totalScore = totalScore;
		}

		public int getLevelBeaten() {
			return levelBeaten;
		}
		public void setLevelBeaten(int levelBeaten) {
			this.levelBeaten = levelBeaten;
		}

		public String getPlayerName() {
			return playerName;
		}
		public void setPlayerName(String playerName) {
			this.playerName = playerName;
		}
		/*------------------------------------------------------------------*/
	}
	
}
