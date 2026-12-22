package exercisegenerator.structures.hashing;

@FunctionalInterface
public interface ProbingFunction {

    int apply(int iteration);

    default boolean isQuadratic() {
        return false;
    }

}
