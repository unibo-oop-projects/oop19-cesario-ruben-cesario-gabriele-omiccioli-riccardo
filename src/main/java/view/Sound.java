package view;

import java.util.HashMap;
import java.util.Map;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class Sound {

    private static final double INITIAL_VOLUME = 0.1;

    private Map<String, Media> soundCache = new HashMap<>();;
    private MediaPlayer mediaPlayer;

    public Sound() {
        soundCache.put("menuMusic", new Media(ClassLoader.getSystemResource("sounds/menu_music.mp3").toString()));
        soundCache.put("mouseOver", new Media(ClassLoader.getSystemResource("sounds/mouse_over.wav").toString()));
    }

    /**
     * Sets the volume of the media player (0 min, 1 max).
     * @param value
     */
    public void setVolume(final double value) {
        this.mediaPlayer.setVolume(value);;
    }

    /**
     * @param key
     */
    public void play(final String key) {
        mediaPlayer = new MediaPlayer(soundCache.get(key));
        mediaPlayer.setVolume(INITIAL_VOLUME);
        mediaPlayer.play();
    }

    /**
     * 
     */
    public void stop() {
        mediaPlayer.stop();
    }
}
