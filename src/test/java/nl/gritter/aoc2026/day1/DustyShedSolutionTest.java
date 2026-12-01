package nl.gritter.aoc2026.day1;

import static nl.gritter.aoc2026.SolutionTestRunner.SolutionPart.PART_ONE;
import static nl.gritter.aoc2026.SolutionTestRunner.SolutionPart.PART_TWO;
import static nl.gritter.aoc2026.SolutionTestRunner.printEvaluatedInput;
import static org.junit.jupiter.api.Assertions.assertEquals;

import nl.gritter.aoc2026.solution.input.ResourceSolutionInput;
import nl.gritter.aoc2026.solution.input.SolutionInput;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for Advent of Code 2026 <a href="https://adventofcode.com/2026/day/1">day 1</a>'s solution ({@link DustyShedSolution}).
 */
public class DustyShedSolutionTest {

    private static final SolutionInput SAMPLE = new ResourceSolutionInput("sample", DustyShedSolutionTest.class);
    private static final SolutionInput INPUT = new ResourceSolutionInput("input", DustyShedSolutionTest.class);

    private DustyShedSolution solution;

    @BeforeEach
    public void setUp() {
        solution = new DustyShedSolution();
    }

    @Test
    public void evaluateInputs() {
        printEvaluatedInput(solution, PART_ONE, SAMPLE);
        printEvaluatedInput(solution, PART_ONE, INPUT);
        printEvaluatedInput(solution, PART_TWO, SAMPLE);
        printEvaluatedInput(solution, PART_TWO, INPUT);
    }

    @Test
    public void shouldPassPartOneSample() {
        assertEquals(
                186276L,
                solution.evaluatePartOne(SAMPLE));
    }

    @Test
    public void shouldPassPartOneInput() {
        assertEquals(
                273992372L,
                solution.evaluatePartOne(INPUT));
    }

    @Test
    public void shouldPassPartTwoSample() {
        assertEquals(
                193050L,
                solution.evaluatePartTwo(SAMPLE));
    }

    @Test
    public void shouldPassPartTwoInput() {
        assertEquals(
                100606968L,
                solution.evaluatePartTwo(INPUT));
    }
}
