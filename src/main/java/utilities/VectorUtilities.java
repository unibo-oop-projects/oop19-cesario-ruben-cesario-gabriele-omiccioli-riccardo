package utilities;

public class VectorUtilities implements MathVector {

    /**
     * 
     */
    @Override
    public Point2D components(final Vector2D vector) {
        Point2D components = new Point2D();
        components.setX(Math.abs(vector.getModule() * Math.sin(Math.toRadians(vector.getAngle()))));
        components.setY(Math.abs(vector.getModule() * Math.cos(Math.toRadians(vector.getAngle()))));
        return components;
    }

    /**
     * 
     */
    @Override
    public Vector2D opposite(final Vector2D vector) {
        return new Vector2D(vector.getOriginPoint(), vector.getModule(), vector.getAngle() + Math.PI);
    }

    /**
     * 
     */
    @Override
    public Vector2D add(final Vector2D vector1, final Vector2D vector2) {
        Vector2D sumVector = new Vector2D();
        double sumX = 0;
        double sumY = 0;
        sumX = vector1.getModule() * Math.sin(Math.toRadians(vector1.getAngle())) + vector2.getModule() * Math.sin(Math.toRadians(vector2.getAngle()));
        sumY = vector1.getModule() * Math.cos(Math.toRadians(vector1.getAngle())) + vector2.getModule() * Math.cos(Math.toRadians(vector2.getAngle()));
        sumVector.setModule(Math.sqrt(Math.pow(sumX, 2) + Math.pow(sumY, 2)));
        if ((sumX == 0) && (sumY >= 0)) {
            sumVector.setAngle(0);
        } else if (sumX == 0 && sumY <= 0) {
            sumVector.setAngle(180);
        } else {
            if (sumX > 0) {
                if (sumY > 0) {
                    sumVector.setAngle(Math.toDegrees(Math.atan(sumY / sumX)));
                } else {
                    sumVector.setAngle(Math.toDegrees(Math.atan(sumY / sumX) + Math.PI / 2));
                }
            } else {
                if (sumY < 0) {
                    sumVector.setAngle(Math.toDegrees(Math.atan(sumY / sumX) + Math.PI));
                } else {
                    sumVector.setAngle(Math.toDegrees(Math.atan(sumY / sumX) + Math.PI * 3 / 2));
                }
            }
        }
        return sumVector;
    }

    /**
     * 
     */
    @Override
    public Vector2D sub(final Vector2D vector1, final Vector2D vector2) {
        // TODO Auto-generated method stub
        return null;
    }

}
