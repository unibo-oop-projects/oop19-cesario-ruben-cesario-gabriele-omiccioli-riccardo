package utilities;

/**
 * Models a pair of two object.
 * @param <X> the type of the first object.
 * @param <Y> the type of the second object.
 */
public class Pair<X,Y> {

    private final X first;
    private final Y second;
    
    public Pair(X first, Y second) {
        this.first = first;
        this.second = second;
    }
    
    /**
     * Returns the first member of the pair.
     * @return the first member of the pair.
     */
    public X getFirst() {
        return this.first;
    }
    
    /**
     * Returns the second member of the pair.
     * @return the second member of the pair.
     */
    public Y getSecond() {
        return this.second;
    }

}
