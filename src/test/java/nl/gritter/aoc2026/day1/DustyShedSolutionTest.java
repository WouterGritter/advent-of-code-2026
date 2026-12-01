package nl.gritter.aoc2026.day1;

import static nl.gritter.aoc2026.SolutionTestHelper.printEvaluatedInput;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for Advent of Code 2026 <a href="https://adventofcode.com/2026/day/1">day 1</a>'s solution ({@link DustyShedSolution}).
 */
public class DustyShedSolutionTest {

    private DustyShedSolution solution;

    @BeforeEach
    public void setUp() {
        solution = new DustyShedSolution();
    }

    @Test
    public void evaluateInput() {
        printEvaluatedInput(
                solution,
                "sample",
                getClass().getResourceAsStream("sample.txt"));
        printEvaluatedInput(
                solution,
                "input",
                getClass().getResourceAsStream("input.txt"));
    }

    @Test
    public void shouldPassSampleInput() {
        assertEquals(
                186276L,
                solution.evaluate(getClass().getResourceAsStream("sample.txt")));
    }

    @Test
    public void shouldPassInput() {
        assertEquals(
                273992372L,
                solution.evaluate(getClass().getResourceAsStream("input.txt")));
    }
}
