package exercisegenerator.structures.hashing;

import java.util.*;

import exercisegenerator.structures.*;

public record HashResult(IntegerList[] result, Map<Integer, List<Integer>> collisions) {}
