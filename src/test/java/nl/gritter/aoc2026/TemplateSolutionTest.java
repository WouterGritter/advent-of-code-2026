package nl.gritter.aoc2026;

import static nl.gritter.aoc2026.SolutionTestRunner.SolutionPart.PART_ONE;
import static nl.gritter.aoc2026.SolutionTestRunner.SolutionPart.PART_TWO;
import static nl.gritter.aoc2026.SolutionTestRunner.printEvaluatedInput;
import static org.junit.jupiter.api.Assertions.assertEquals;

import nl.gritter.aoc2026.solution.input.ResourceSolutionInput;
import nl.gritter.aoc2026.solution.input.SolutionInput;
import nl.gritter.aoc2026.solution.input.StringSolutionInput;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * TODO: Fill in both X's.
 * Tests for Advent of Code 2026 <a href="https://adventofcode.com/2026/day/X">day X</a>'s
 * solution ({@link TemplateSolution}).
 */
public class TemplateSolutionTest {

    private static final SolutionInput EXAMPLE = new StringSolutionInput("example", "example input");
    private static final SolutionInput INPUT = new ResourceSolutionInput("input", TemplateSolutionTest.class);

    private TemplateSolution solution;

    @BeforeEach
    public void setUp() {
        solution = new TemplateSolution();
    }

    @Test
    public void evaluateInputs() {
        printEvaluatedInput(solution, PART_ONE, EXAMPLE);
        printEvaluatedInput(solution, PART_ONE, INPUT);

        printEvaluatedInput(solution, PART_TWO, EXAMPLE);
        printEvaluatedInput(solution, PART_TWO, INPUT);
    }

    @Test
    public void shouldPassPartOneExample() {
        assertEquals(
                0L,
                solution.evaluatePartOne(EXAMPLE));
    }

    @Test
    public void shouldPassPartOneInput() {
        assertEquals(
                0,
                solution.evaluatePartOne(INPUT));
    }

    @Test
    public void shouldPassPartTwoExample() {
        assertEquals(
                0L,
                solution.evaluatePartTwo(EXAMPLE));
    }

    @Test
    public void shouldPassPartTwoInput() {
        assertEquals(
                0,
                solution.evaluatePartTwo(INPUT));
    }
}
