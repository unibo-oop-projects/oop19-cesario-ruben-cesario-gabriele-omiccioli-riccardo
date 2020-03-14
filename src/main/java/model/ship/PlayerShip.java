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
    void addToScore(int scorePoints);

    /*CLASS SETTERS & GETTERS------------------------------------------------
    public PlayerScore getScore();
    public void setScore(PlayerScore newScore);
    -------------------------------------------------------------------------*/

    /**
     * The model of the player score: bounds each score to a name 
     * of some significance.
     */
    class PlayerScore {

        private static final String DEFAULT_NAME = "OverGit_Bot";

        private String playerName;
        private int totalScore;
        private int levelBeaten;

        public PlayerScore() {
            this(DEFAULT_NAME, 0, 0);
        }
        public PlayerScore(final String playerName) {
            this(playerName, 0, 0);
        }
        public PlayerScore(final String playerName, final int totalScore, final int levelBeaten) {
            this.playerName = playerName;
            this.totalScore = totalScore;
            this.levelBeaten = levelBeaten;
        }

        /*SETTERS & GETTERS------------------------------------------------*/
        /**
         * Returns the total score points of this score.
         * @return the total score points of this score.
         */
        public int getTotalScore() {
            return totalScore;
        }
        /**
         * Sets the total score points of this score to a new value.
         * @param newTotalScore : the new value of the total score points of this score.
         */
        public void setTotalScore(final int newTotalScore) {
            this.totalScore = newTotalScore;
        }

        /**
         * Returns the number of level beaten by the owner of this score.
         * @return the number of level beaten by the owner of this score.
         */
        public int getLevelBeaten() {
            return levelBeaten;
        }
        /**
         * Sets the number of level beaten by the owner of this score to a new value.
         * @param levelBeaten : the new value of the number of level beaten by the owner of this score.
         */
        public void setLevelBeaten(final int levelBeaten) {
            this.levelBeaten = levelBeaten;
        }

        /**
         * Returns the name of the owner of this score.
         * @return the name of the owner of this score.
         */
        public String getPlayerName() {
            return playerName;
        }
        /**
         * Sets the name of the owner of this score to a new value.
         * @param playerName : the new value of the name of the owner of this score.
         */
        public void setPlayerName(final String playerName) {
            this.playerName = playerName;
        }
        /*------------------------------------------------------------------*/
    }

}
