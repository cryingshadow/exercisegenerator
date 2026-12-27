package exercisegenerator.structures.graphs;

public record BellmanFordStep<V>(V predecessor, V node, int distance, int iteration) {

    @Override
    public String toString() {
        if (this.predecessor() == null) {
            return String.format("%s: %d", this.node(), this.distance());
        } else {
            return String.format("%s $\\to$ %s: %d", this.predecessor(), this.node(), this.distance());
        }
    }

}
