package utilities;

/**
 *  Models a vector in a n-dimensional space.
 */
public interface MathVector {

    /**
     * Returns the components of this vector.
     * @return the components of this vector.
     */
    Point components();

    /**
     * Returns a new vector opposite of this vector.
     * @return a new vector opposite of this vector.
     */
    MathVector opposite();

    /**
     * Sums this vector with another one.
     * @param v : the vector to be added.
     * @return a new vector, sum between this vector and the one specified.
     */
    MathVector add(MathVector v);
    /**
     * Determines the difference between this vector and another one.
     * @param v : the vector to be subtracted.
     * @return a new vector, difference between this vector and the one specified.
     */
    default MathVector sub(MathVector v) {
        return this.add(v.opposite());
    }

}