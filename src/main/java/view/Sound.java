package view;

import java.util.HashMap;
import java.util.Map;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class Sound {

    // Initial volume value of 0.1 = 10% max volume
    private static final double INITIAL_VOLUME = 0.1;

    // Variable used for volume control
    private double volume = INITIAL_VOLUME;

    private Map<String, Media> soundCache = new HashMap<>();;
    private MediaPlayer musicPlayer;

    public Sound() {
        soundCache.put("menuMusic", new Media(ClassLoader.getSystemResource("sounds/menu_music.mp3").toString()));
        soundCache.put("arenaMusic1", new Media(ClassLoader.getSystemResource("sounds/arena_music_1.mp3").toString()));
        soundCache.put("arenaMusic2", new Media(ClassLoader.getSystemResource("sounds/arena_music_2.mp3").toString()));

        soundCache.put("shoot1", new Media(ClassLoader.getSystemResource("sounds/shoot_1.wav").toString()));
        soundCache.put("shoot2", new Media(ClassLoader.getSystemResource("sounds/shoot_2.wav").toString()));

        soundCache.put("mouseOver", new Media(ClassLoader.getSystemResource("sounds/mouse_over.wav").toString()));
        soundCache.put("mouseClick", new Media(ClassLoader.getSystemResource("sounds/mouse_click.wav").toString()));
    }

    /**
     * Sets the volume of the media player (0 min, 1 max).
     * @param value
     */
    public void setVolume(final double value) {
        this.volume = value;
    }

    /**
     * @param key
     */
    public void play(final String key) {
        MediaPlayer mediaPlayer = new MediaPlayer(soundCache.get(key));
        mediaPlayer.setVolume(this.volume);
        mediaPlayer.play();
        mediaPlayer.setOnEndOfMedia(() -> mediaPlayer.dispose());
    }

    /**
     * @param key
     */
    public void playMusic(final String key) {
        musicPlayer = new MediaPlayer(soundCache.get(key));
        musicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        musicPlayer.setVolume(this.volume);
        musicPlayer.play();
    }

    /**
     * @param key
     */
    public void changeMusic(final String key) {
        if (musicPlayer != null) {
            if (musicPlayer.getStatus() == MediaPlayer.Status.PLAYING) {
                musicPlayer.stop();
            }
        }
        playMusic(key);
    }

}
