package controller.stagehandler.playerhandler;

public interface PlayerHandler {

    /**
     * Finds, if presents, the mapped Key and set its value to true.
     * @param key
     */
    void update(Key key);

    /**
     * Tells the player how to act according to the keys
     * pressed by the user.
     */
    void computeAction();

}
