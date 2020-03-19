package utilities.math;

/**
 *  Models functions for 2-dimensional vectors.
 */
public interface Vector2D {

    /**
     * Returns a new Point2D containing the components of this vector.
     * @return the components of this vector.
     */
    Point2D components();

    /**
     * Returns the module of the vector.
     * @return the module of the vector.
     */
    double module();

    /**
     * Returns a new vector opposite of the vector.
     * @return a new vector opposite of the vector.
     */
    Vector2D opposite();

    /**
     * Sums the two vectors.
     * @param vector
     * @return a new vector, sum between the two vectors.
     */
    Vector2D add(Vector2D vector);

    /**
     * Determines the difference between the first vector and the second vector.
     * @param vector
     * @return a new vector, difference between the two vectors.
     */
    default Vector2D sub(Vector2D vector) {
        return this.add(vector.opposite());
    }

    /**
     * Scalar multiplication of the vector.
     * @param scalar
     * @return a new vector containing the result of the scalar multiplication.
     */
    Vector2D multiply(double scalar);

}
