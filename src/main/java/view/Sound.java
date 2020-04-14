package view;

import java.util.HashMap;
import java.util.Map;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;

public final class Sound {

    // Initial volume value of 0.1 = 10% max volume
    private static final double INITIAL_VOLUME = 0.1;

    // Step of the volume to be increased or decreased
    private static final double VOLUME_STEP = 0.1;

    // Variable used for volume control
    private static double volume = INITIAL_VOLUME;

    // Variable used to activate or deactivate music
    private static Boolean music = true;

    private static final Map<String, MediaPlayer> SOUND_CACHE = new HashMap<>();;
    private static MediaPlayer musicPlayer;

    private static MediaPlayer shootSound = new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/shoot_1.wav").toString()));
    public static MediaPlayer getShootSound() {
        return shootSound;
    }

    private Sound() {
    }

    static {
        initialize();
    }

    private static void initialize() {
        SOUND_CACHE.put("menuMusic", new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/menu_music.mp3").toString())));
        SOUND_CACHE.put("arenaMusic1", new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/arena_music_1.mp3").toString())));
        SOUND_CACHE.put("arenaMusic2", new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/arena_music_2.mp3").toString())));
        SOUND_CACHE.put("elevatorMusic", new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/elevator_music.mp3").toString())));

        SOUND_CACHE.put("shoot1", new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/shoot_1.wav").toString())));
        SOUND_CACHE.put("shoot2", new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/shoot_2.wav").toString())));
        SOUND_CACHE.put("pew", new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/pew.wav").toString())));

        SOUND_CACHE.put("collision1", new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/collision_1.wav").toString())));
        SOUND_CACHE.put("punch", new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/punch.wav").toString())));

        SOUND_CACHE.put("explosion1", new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/explosion_1.wav").toString())));
        SOUND_CACHE.put("explosion3", new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/explosion_3.wav").toString())));

        SOUND_CACHE.put("alarmDouble2", new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/alarm_double_2.wav").toString())));
        SOUND_CACHE.put("alarmSingle1", new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/alarm_single_1.wav").toString())));

        SOUND_CACHE.put("yay", new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/yay.wav").toString())));

        SOUND_CACHE.put("mouseOver", new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/mouse_over.wav").toString())));
        SOUND_CACHE.put("mouseClick", new MediaPlayer(new Media(ClassLoader.getSystemResource("sounds/mouse_click.wav").toString())));
    }

    /**
     * @param key
     */
    public static void play(final String key) {
        SOUND_CACHE.get(key).setVolume(volume);
        SOUND_CACHE.get(key).play();
        SOUND_CACHE.get(key).seek(Duration.ZERO);
    }

    /**
     * @param key
     */
    public static void playMusic(final String key) {
        musicPlayer = SOUND_CACHE.get(key);
        musicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        if (music) {
            musicPlayer.setVolume(volume);
        } else {
            musicPlayer.setVolume(0);
        }
        musicPlayer.play();
    }

    /**
     * @param key
     */
    public static void changeMusic(final String key) {
        // If the musicPlayer exists
        if (musicPlayer != null) {
            // If the musicPlayer is playing
            if (musicPlayer.getStatus() == MediaPlayer.Status.PLAYING) {
                // If the music to be started is not the one currently being played
                if (musicPlayer.getMedia() != SOUND_CACHE.get(key).getMedia()) {
                    musicPlayer.stop();
                    playMusic(key);
                }
            }
        } else {
            playMusic(key);
        }
    }

    /**
     * Sets the volume of the media player (0 min, 1 max).
     * @param value
     */
    public static void setVolume(final double value) {
        if (value >= 0 && value <= 1) {
            volume = value;
            refreshMusicVolume();
        }
    }

    /**
     * Returns the volume of the media player (0 min, 1 max).
     * @return volume
     */
    public static double getVolume() {
        return volume;
    }

    /**
     * Decrease volume by VOLUME_STEP.
     */
    public static void decreaseVolume() {
        if (volume - VOLUME_STEP >= 0) {
            volume = volume - VOLUME_STEP;
            refreshMusicVolume();
        }
    }

    /**
     * Increase volume by VOLUME_STEP.
     */
    public static void increaseVolume() {
        if (volume + VOLUME_STEP <= 1) {
            volume = volume + VOLUME_STEP;
            refreshMusicVolume();
        }
    }

    /**
     * Refresh the volume of the players.
     */
    private static void refreshMusicVolume() {
        if (musicPlayer != null) {
            if (music) {
                musicPlayer.setVolume(volume);
            }
        }
    }

    /**
     * Returns the value of the music variable, used to decide if music should be playing.
     * @return music
     */
    public static Boolean isMusicActive() {
        return music;
    }

    /**
     * Sets the value of music variable, used to decide if music should be playing.
     * @param value
     */
    public static void setMusicActive(final Boolean value) {
        music = value;
        if (music) {
            musicPlayer.setVolume(volume);
        } else {
            musicPlayer.setVolume(0);
        }
    }

}
