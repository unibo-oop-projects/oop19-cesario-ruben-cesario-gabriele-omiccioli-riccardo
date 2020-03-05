package view;

import application.Main;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;

/**
 * The Controller related to the arena.fxml GUI.
 *
 */
public final class ArenaUIController {

    private double playerSpaceshipX = Main.getStage().getWidth() / 2;
    private double playerSpaceshipY = Main.getStage().getHeight() / 2;

    private double playerSpaceshipAngle = 0;

    @FXML
    private ImageView playerSpaceship;

    
    
    public void moveDown() {
        playerSpaceshipY = playerSpaceshipY + 1;
        System.out.println(playerSpaceshipX + " | " + playerSpaceshipY + " | " + playerSpaceshipAngle);
        playerSpaceship.setLayoutY(playerSpaceshipY);
    }

    public void moveUp() {
        playerSpaceshipY = playerSpaceshipY - 1;
        System.out.println(playerSpaceshipX + " | " + playerSpaceshipY + " | " + playerSpaceshipAngle);
        playerSpaceship.setLayoutY(playerSpaceshipY);
    }

    public void moveRight() {
        playerSpaceshipAngle = playerSpaceshipAngle + 1;
        System.out.println(playerSpaceshipX + " | " + playerSpaceshipY + " | " + playerSpaceshipAngle);
        playerSpaceship.setRotate(playerSpaceshipAngle);
    }

    public void moveLeft() {
        playerSpaceshipAngle = playerSpaceshipAngle - 1;
        System.out.println(playerSpaceshipX + " | " + playerSpaceshipY + " | " + playerSpaceshipAngle);
        playerSpaceship.setRotate(playerSpaceshipAngle);
    }

}
