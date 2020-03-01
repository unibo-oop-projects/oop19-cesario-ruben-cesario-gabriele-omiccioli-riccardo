package utilities;

import java.awt.Dimension;
import java.awt.Toolkit;

public class ScreenUtilities {

    //  4K resolution width and height in pixels.
    static final double WIDTH_4K   = 3840;
    static final double HEIGHT_4K  = 2160;

    // QHD resolution width and height in pixels.
    static final double WIDTH_QHD  = 2560;
    static final double HEIGHT_QHD = 1440;

    // FHD resolution width and height in pixels.
    static final double WIDTH_FHD  = 1920;
    static final double HEIGHT_FHD = 1080;

    // HDP resolution width and height in pixels.
    static final double WIDTH_HDP  = 1600;
    static final double HEIGHT_HDP =  900;

    //  HD resolution width and height in pixels.
    static final double WIDTH_HD   = 1280;
    static final double HEIGHT_HD  =  720;

    // Aspect ratio of the resolutions used in the game.
    static final double ASPECT_RATIO = 16 / 9;

    // Scale factors compared to 4k resolution.
    static final double SCALE_FACTOR_4K  = 1; 
    static final double SCALE_FACTOR_QHD = HEIGHT_QHD / HEIGHT_4K; // ~= 0.66667
    static final double SCALE_FACTOR_FHD = HEIGHT_FHD / HEIGHT_4K; //  = 0.5
    static final double SCALE_FACTOR_HDP = HEIGHT_HDP / HEIGHT_4K; // ~= 0.41667
    static final double SCALE_FACTOR_HD  = HEIGHT_HD  / HEIGHT_4K; // ~= 0.33334

    // Variables used to store the current game resolution.
    private double currentWidth = 0;
    private double currentHeight = 0;

    // Variable used to store the scale factor of the current game resolution.
    private double currentScaleFactor = 0;

    /**
     * Check the screen resolution and set the resolution to be lower than the screen resolution.
     * In case of HDP resolution, unrecognized resolution or resolution not in 16/9 aspect ratio, 
     * set the resolution to HD.
     */
    public void initializeScreenSize() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        final int screenWidth = (int) screenSize.getWidth();
        final int screenHeight = (int) screenSize.getHeight();

        if (screenWidth == WIDTH_4K && screenHeight == HEIGHT_4K) {
            setQHDResolution();
            currentScaleFactor = SCALE_FACTOR_QHD;
        } else if (screenWidth == WIDTH_QHD && screenHeight == HEIGHT_QHD) {
            setFHDResolution();
            currentScaleFactor = SCALE_FACTOR_FHD;
        } else if (screenWidth == WIDTH_FHD && screenHeight == HEIGHT_FHD) {
            setHDPResolution();
            currentScaleFactor = SCALE_FACTOR_HDP;
        } else {
            setHDResolution();
            currentScaleFactor = SCALE_FACTOR_HD;
        }

    }

    /**
     * Set the current game resolution to the next bigger resolution allowed.
     * The function returns and integer value corresponding to the operation executed: 
     *  4 if the current resolution was already the max resolution allowed,
     *  4 if 4K resolution is set,
     *  3 if QHD resolution is set,
     *  2 if FHD resolution is set,
     *  1 if HDP resolution is set,
     * -1 in case of current resolution not recognized.
     * @return value representing which resolution is set or if there was any error.
     */
    public int setNextResolution() {
        if (currentHeight == HEIGHT_4K) {
            return 4;
        } else if (currentHeight == HEIGHT_QHD) {
            set4KResolution();
            return 4;
        } else if (currentHeight == HEIGHT_FHD) {
            setQHDResolution();
            return 3;
        } else if (currentHeight == HEIGHT_HDP) {
            setFHDResolution();
            return 2;
        } else if (currentHeight == HEIGHT_HD) {
            setHDPResolution();
            return 1;
        } else {
            return -1;
        }
    }

    /**
     * Set the current game resolution to the next smaller resolution allowed.
     * The function returns and integer value corresponding to the operation executed: 
     *  0 if the current resolution was already the min resolution allowed,
     *  0 if  HD resolution is set,
     *  1 if HDP resolution is set,
     *  2 if FHD resolution is set,
     *  3 if QHD resolution is set,
     * -1 in case of current resolution not recognized.
     * @return value representing which resolution is set or if there was any error.
     */
    public int setPreviousResolution() {
        if (currentHeight == HEIGHT_4K) {
            return 0;
        } else if (currentHeight == HEIGHT_HDP) {
            setHDResolution();
            return 0;
        } else if (currentHeight == HEIGHT_FHD) {
            setHDPResolution();
            return 1;
        } else if (currentHeight == HEIGHT_QHD) {
            setFHDResolution();
            return 2;
        } else if (currentHeight == HEIGHT_4K) {
            setQHDResolution();
            return 3;
        } else {
            return -1;
        }
    }

    /**
     * @return Return the current resolution width in pixels. 
     */
    public double getCurrentWidth() {
        return currentWidth;
    }

    /**
     * @return Return the current resolution height in pixels. 
     */
    public double getCurrentHeight() {
        return currentHeight;
    }

    /**
     * @return Return the current resolution scale factor relative to 4K resolution. 
     */
    public double getCurrentScaleFactor() {
        return currentScaleFactor;
    }

    /**
     * Set the game resolution and scale factor.
     * @param width the width to be set in pixels.
     * @param height the height to be set in pixels.
     * @param scaleFactor the scale factor to be set.
     */
    public void setResolution(final double width, final double height, final double scaleFactor) {
        this.currentWidth = width;
        this.currentHeight = height;
        this.currentScaleFactor = scaleFactor;
    }

    /**
     * Set the game resolution to 4K.
     */
    public void set4KResolution() {
        currentWidth = WIDTH_4K;
        currentHeight = HEIGHT_4K;
        currentScaleFactor = SCALE_FACTOR_4K;
    }

    /**
     * Set the game resolution to QHD.
     */
    public void setQHDResolution() {
        currentWidth = WIDTH_QHD;
        currentHeight = HEIGHT_QHD;
        currentScaleFactor = SCALE_FACTOR_QHD;
    }

    /**
     * Set the game resolution to FHD.
     */
    public void setFHDResolution() {
        currentWidth = WIDTH_FHD;
        currentHeight = HEIGHT_FHD;
        currentScaleFactor = SCALE_FACTOR_FHD;
    }

    /**
     * Set the game resolution to HDP.
     */
    public void setHDPResolution() {
        currentWidth = WIDTH_HDP;
        currentHeight = HEIGHT_HDP;
        currentScaleFactor = SCALE_FACTOR_HDP;
    }

    /**
     * Set the game resolution to HD.
     */
    public void setHDResolution() {
        currentWidth = WIDTH_HD;
        currentHeight = HEIGHT_HD;
        currentScaleFactor = SCALE_FACTOR_HD;
    }

}
