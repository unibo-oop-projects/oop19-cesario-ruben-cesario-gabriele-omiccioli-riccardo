import org.junit.jupiter.api.Test;

import utilities.math.Vector2DImpl;

public class TestVector2D {

    /**
     * Testing getXComponent
     */
    @Test
    void test() {
        final Vector2DImpl vector = new Vector2DImpl(10.0, 0.0);
        assert vector.components().getX() == 10.0;
    }

}
