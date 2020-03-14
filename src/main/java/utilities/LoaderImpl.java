package utilities;

import java.io.File;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * @see Loader
 */
public final class LoaderImpl implements Loader {

    private LoaderImpl() {
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Image loadImage(final String path) {
        final File file = new File(path);
        return new Image(file.toURI().toString());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ImageView loadImageView(final String path) {
        final Image image = loadImage(path);
        final ImageView imageView = new ImageView();
        imageView.setImage(image);
        imageView.setFitWidth(image.getWidth());
        imageView.setFitHeight(image.getHeight());
        return imageView;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void changeImageView(final String path, final ImageView imageView) {
        final Image image = loadImage(path);
        imageView.setImage(image);
        imageView.setFitWidth(image.getWidth());
        imageView.setFitHeight(image.getHeight());
    }

}
