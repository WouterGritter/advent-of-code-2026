package nl.gritter.aoc2026.day2;

import static nl.gritter.aoc2026.SolutionTestRunner.SolutionPart.PART_ONE;
import static nl.gritter.aoc2026.SolutionTestRunner.SolutionPart.PART_TWO;
import static nl.gritter.aoc2026.SolutionTestRunner.printEvaluatedInput;

import nl.gritter.aoc2026.solution.input.ResourceSolutionInput;
import nl.gritter.aoc2026.solution.input.SolutionInput;
import nl.gritter.aoc2026.solution.input.StringSolutionInput;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for Advent of Code 2026 <a href="https://adventofcode.com/2026/day/2">day 2</a>'s solution ({@link FulminatingFarmlandSolution}).
 */
public class FulminatingFarmlandSolutionTest {

    private static final SolutionInput EXAMPLE_ONE = new StringSolutionInput("example one", "obbvb");
    private static final SolutionInput EXAMPLE_TWO = new StringSolutionInput("example two", "roygbv");
    private static final SolutionInput EXAMPLE_THREE = new StringSolutionInput("example three", "vbgyor");
    private static final SolutionInput EXAMPLE_FOUR = new StringSolutionInput("example four", "vvvvvv");
    private static final SolutionInput EXAMPLE_FIVE = new StringSolutionInput("example five", "rybryb");
    private static final SolutionInput EXAMPLE_SIX = new StringSolutionInput("example six", "vrvbvg");
    private static final SolutionInput EXAMPLE_SEVEN = new StringSolutionInput("example seven", "groovyyoyo");
    private static final SolutionInput EXAMPLE_EIGHT = new StringSolutionInput("example eight", "roygbvroygbvroygbv");
    private static final SolutionInput INPUT = new ResourceSolutionInput("input", FulminatingFarmlandSolutionTest.class);

    private FulminatingFarmlandSolution solution;

    @BeforeEach
    public void setUp() {
        solution = new FulminatingFarmlandSolution();
    }

    @Test
    public void evaluateInputs() {
        printEvaluatedInput(solution, PART_ONE, EXAMPLE_ONE);
        printEvaluatedInput(solution, PART_ONE, EXAMPLE_TWO);
        printEvaluatedInput(solution, PART_ONE, EXAMPLE_THREE);
        printEvaluatedInput(solution, PART_ONE, EXAMPLE_FOUR);
        printEvaluatedInput(solution, PART_ONE, INPUT);

        printEvaluatedInput(solution, PART_TWO, EXAMPLE_FIVE);
        printEvaluatedInput(solution, PART_TWO, EXAMPLE_SIX);
        printEvaluatedInput(solution, PART_TWO, EXAMPLE_SEVEN);
        printEvaluatedInput(solution, PART_TWO, EXAMPLE_EIGHT);
        printEvaluatedInput(solution, PART_TWO, INPUT);
    }

    @Test
    public void shouldPassPartOneExamples() {
        Assertions.assertEquals(
                16,
                solution.evaluatePartOne(EXAMPLE_ONE));

        Assertions.assertEquals(
                11,
                solution.evaluatePartOne(EXAMPLE_TWO));

        Assertions.assertEquals(
                30,
                solution.evaluatePartOne(EXAMPLE_THREE));

        Assertions.assertEquals(
                35,
                solution.evaluatePartOne(EXAMPLE_FOUR));
    }

    @Test
    public void shouldPassPartOneInput() {
        Assertions.assertEquals(
                3505,
                solution.evaluatePartOne(INPUT));
    }

    @Test
    public void shouldPassPartTwoExamples() {
        Assertions.assertEquals(
                32,
                solution.evaluatePartTwo(EXAMPLE_FIVE));

        Assertions.assertEquals(
                33,
                solution.evaluatePartTwo(EXAMPLE_SIX));

        Assertions.assertEquals(
                55,
                solution.evaluatePartTwo(EXAMPLE_SEVEN));

        Assertions.assertEquals(
                103,
                solution.evaluatePartTwo(EXAMPLE_EIGHT));
    }

    @Test
    public void shouldPassPartTwoInput() {
        Assertions.assertEquals(
                5869,
                solution.evaluatePartTwo(INPUT));
    }
}
