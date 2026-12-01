package nl.gritter.aoc2026;

import java.io.InputStream;

/**
 * Represents a solution to an <a href="https://adventofcode.com/2026">Advent of Code 2026</a> day.
 * Each solution is expected to have {@link #evaluate(InputStream)} called exactly once after
 * instantiating the class.
 */
public interface Solution {

    long evaluate(InputStream input);

    String name();
}
