package utilities;

import java.io.File;
import javafx.scene.image.Image;

public final class ImageLoader {

    private ImageLoader() {
    }

    public static Image loadImage(final String path) {
        final File file = new File(path);
        return new Image(file.toURI().toString());
    }
}
