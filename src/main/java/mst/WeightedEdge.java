
package mst;

public class WeightedEdge<T> {

    private final T source;
    private final T destination;
    private final int weight;

    public WeightedEdge(T source, T destination, int weight) {
        if (source == null || destination == null) {
            throw new IllegalArgumentException(
                    "Vertex tidak boleh null"
            );
        }

        if (weight < 0) {
            throw new IllegalArgumentException(
                    "Bobot tidak boleh negatif"
            );
        }

        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    public T getSource() {
        return source;
    }

    public T getDestination() {
        return destination;
    }

    public int getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return source + " -- " + destination
                + " (bobot: " + weight + ")";
    }
}
