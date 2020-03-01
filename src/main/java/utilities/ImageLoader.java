package utilities;

import java.io.File;
import javafx.scene.image.Image;

public final class ImageLoader {

    private ImageLoader() {

    }

    public static Image loadImage(final String path) {
        File file = new File(path);
        Image image = new Image(file.toURI().toString());
        return image;
    }
}
