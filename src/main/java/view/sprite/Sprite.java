package view.sprite;

public interface Sprite {

    /**
     * Load the image located at the specific path 
     * @param path
     */
    void changeImage(final String path);
    
    /**
     * Associates the current image to the view component of this.
     */
    void loadCurrentImage();
}
