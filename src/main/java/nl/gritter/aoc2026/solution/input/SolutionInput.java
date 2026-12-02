package nl.gritter.aoc2026.solution.input;

import java.io.InputStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public interface SolutionInput {

    String label();

    InputStream inputStream();

    Stream<String> lines();

    Stream<Character> characters();

    default Stream<Long> linesAsLongs() {
        return lines().map(Long::valueOf);
    }

    default LongStream linesAsLongStream() {
        return lines().mapToLong(Long::parseLong);
    }
}
