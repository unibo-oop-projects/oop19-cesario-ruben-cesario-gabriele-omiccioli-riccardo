package utilities;

/**
 *  Models a vector in a n-dimensional space.
 */
public interface Vector {

    /**
     * Returns the components of this vector.
     * @return the components of this vector.
     */
    public Point components();
    
    /**
     * Returns a new vector opposite of this vector.
     * @return a new vector opposite of this vector.
     */
    public Vector opposite();
    
    /**
     * Sums this vector with another one.
     * @param v: the vector to be added.
     * @return a new vector, sum between this vector and the one specified.
     */
    public Vector add(Vector v);
    /**
     * Determines the difference between this vector and another one.
     * @param v: the vector to be subtracted.
     * @return a new vector, difference between this vector and the one specified.
     */
    default public Vector sub(Vector v) {
        return this.add(v.opposite());
    }
    
    

}