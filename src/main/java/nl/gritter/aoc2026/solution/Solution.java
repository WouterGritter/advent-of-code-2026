package nl.gritter.aoc2026.solution;

import nl.gritter.aoc2026.solution.input.SolutionInput;

/**
 * Represents a solution to an <a href="https://adventofcode.com/2026">Advent of Code 2026</a> day.
 * Each solution is expected to have {@link #evaluatePartOne(SolutionInput)} OR {@link #evaluatePartTwo(SolutionInput)}
 * called exactly once after instantiating the class.
 */
public interface Solution {

    long evaluatePartOne(SolutionInput input);

    long evaluatePartTwo(SolutionInput input);

    String name();
}
