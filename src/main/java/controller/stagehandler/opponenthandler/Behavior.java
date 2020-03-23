package controller.stagehandler.behaviour;

public interface Behavior {

     void turn();
    
     void move();
    
    /**
     * Try to shoot at the player
     */
     void attack();
}
