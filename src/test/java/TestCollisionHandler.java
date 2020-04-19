package tests;

import org.junit.jupiter.api.Test;

import model.entity.CollidableEntity;
import model.entity.CollidableEntityImpl;
import utilities.math.Point2DImpl;

public class TestCollisionHandler {

    @Test
    public void testNoticeCollision() {
        //--------------------------------------------|position              |radius
        CollidableEntity e1 = new CollidableEntityImpl(new Point2DImpl(0, 0), 3);
        CollidableEntity e2 = new CollidableEntityImpl(new Point2DImpl(0, 3), 3);
        CollidableEntity e3 = new CollidableEntityImpl(new Point2DImpl(0, 6), 3);
        CollidableEntity e4 = new CollidableEntityImpl(new Point2DImpl(0,12), 1);
    }

}
