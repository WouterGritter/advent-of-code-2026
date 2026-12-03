package nl.gritter.aoc2026.day3;

import static nl.gritter.aoc2026.SolutionTestRunner.SolutionPart.PART_ONE;
import static nl.gritter.aoc2026.SolutionTestRunner.SolutionPart.PART_TWO;
import static nl.gritter.aoc2026.SolutionTestRunner.printEvaluatedInput;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import nl.gritter.aoc2026.solution.input.ResourceSolutionInput;
import nl.gritter.aoc2026.solution.input.SolutionInput;
import nl.gritter.aoc2026.solution.input.SolutionInputHelper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for Advent of Code 2026 <a href="https://adventofcode.com/2026/day/3">day 3</a>'s
 * solution ({@link FoggyForestSolution}).
 */
public class FoggyForestSolutionTest {

    private static final List<SolutionInput> PART_ONE_EXAMPLES = SolutionInputHelper.split(
            new ResourceSolutionInput("part-one-examples", FoggyForestSolutionTest.class),
            "");
    private static final List<SolutionInput> PART_TWO_EXAMPLES = SolutionInputHelper.split(
            new ResourceSolutionInput("part-two-examples", FoggyForestSolutionTest.class),
            "");
    private static final SolutionInput INPUT = new ResourceSolutionInput("input", FoggyForestSolutionTest.class);

    private FoggyForestSolution solution;

    @BeforeEach
    public void setUp() {
        solution = new FoggyForestSolution();
    }

    @Test
    public void evaluateInputs() {
        for (SolutionInput example : PART_ONE_EXAMPLES) {
            printEvaluatedInput(solution, PART_ONE, example);
        }
        printEvaluatedInput(solution, PART_ONE, INPUT);

        for (SolutionInput example : PART_ONE_EXAMPLES) {
            printEvaluatedInput(solution, PART_TWO, example);
        }
        for (SolutionInput example : PART_TWO_EXAMPLES) {
            printEvaluatedInput(solution, PART_TWO, example);
        }
        printEvaluatedInput(solution, PART_TWO, INPUT);
    }

    @Test
    public void shouldPassPartOneExamples() {
        List<Long> expected = List.of(1L, 1L, 1L, 1L, 2L, 2L, 2L, 2L, 5L, 30L);
        assertEquals(expected.size(), PART_ONE_EXAMPLES.size());
        for (int i = 0; i < expected.size(); i++) {
            assertEquals(
                    expected.get(i),
                    solution.evaluatePartOne(PART_ONE_EXAMPLES.get(i)),
                    "example #" + (i + 1));
        }
    }

    @Test
    public void shouldPassPartOneInput() {
        assertEquals(
                318L,
                solution.evaluatePartOne(INPUT));
    }

    @Test
    public void shouldPassPartTwoExample() {
        List<Long> expected = List.of(1L, 1L, 1L, 1L, 6L, 6L, 5L, 196L);
        assertEquals(expected.size(), PART_TWO_EXAMPLES.size());
        for (int i = 0; i < expected.size(); i++) {
            assertEquals(
                    expected.get(i),
                    solution.evaluatePartTwo(PART_TWO_EXAMPLES.get(i)),
                    "example #" + (i + 1));
        }
    }

    @Test
    public void shouldPassPartTwoInput() {
        assertEquals(
                1284L,
                solution.evaluatePartTwo(INPUT));
    }
}
