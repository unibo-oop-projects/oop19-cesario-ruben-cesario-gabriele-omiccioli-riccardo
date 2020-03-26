package controller.stagehandler.playerhandler;

public interface PlayerHandler {

    /**
     * Finds, if presents, the mapped key and set its value to true.
     * @param key
     */
    void activate(PlayerAction key);

    /**
     * Finds, if presents, the mapped Key and set its value to false.
     * @param key
     */
    void deactivate(PlayerAction key);

    /**
     * Tells the player how to act according to the keys
     * pressed by the user.
     */
    void computeAction();

    /**
     * Identifies all the given input by the user.
     */
    enum PlayerAction {

        /**
         * Identifies the acceleration input of the Playership given by the user.
         */
        ACCELERATE,

        /**
         * Identifies the clockwise rotation input of the Playership given by the user.
         */
        ROTATE_CLOCKWISE,

        /**
         * Identifies the deceleration input of the Playership given by the user.
         */
        DECELERATE,

        /**
         * Identifies the anticlockwise rotation input of the Playership given by the user.
         */
        ROTATE_ANTICLOCKWISE,

        /**
         * Identifies the shoot input of the Playership given by the user.
         */
        SHOOT;
    }

}
