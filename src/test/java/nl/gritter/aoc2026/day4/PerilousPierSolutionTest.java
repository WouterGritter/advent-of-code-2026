package nl.gritter.aoc2026.day4;

import static nl.gritter.aoc2026.SolutionTestRunner.SolutionPart.PART_ONE;
import static nl.gritter.aoc2026.SolutionTestRunner.SolutionPart.PART_TWO;
import static nl.gritter.aoc2026.SolutionTestRunner.printEvaluatedInput;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;
import nl.gritter.aoc2026.solution.input.ResourceSolutionInput;
import nl.gritter.aoc2026.solution.input.SolutionInput;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for Advent of Code 2026 <a href="https://adventofcode.com/2026/day/4">day 4</a>'s
 * solution ({@link PerilousPierSolution}).
 */
public class PerilousPierSolutionTest {

    private static final SolutionInput PART_ONE_EXAMPLE = new ResourceSolutionInput("part-one-example", PerilousPierSolutionTest.class);
    private static final SolutionInput PART_TWO_EXAMPLE = new ResourceSolutionInput("part-two-example", PerilousPierSolutionTest.class);
    private static final SolutionInput INPUT = new ResourceSolutionInput("input", PerilousPierSolutionTest.class);

    private PerilousPierSolution solution;

    @BeforeEach
    public void setUp() {
        solution = new PerilousPierSolution();
    }

    @Test
    public void shouldCalculatePossibleBarcodesAmountMatchesCalculatePossibleBarcodesSize() {
        assertEquals(
                solution.calculatePossibleBarcodesAmount("rgb"),
                solution.calculatePossibleBarcodes("rgb").size());

        assertEquals(
                solution.calculatePossibleBarcodesAmount("rg?"),
                solution.calculatePossibleBarcodes("rg?").size());

        assertEquals(
                solution.calculatePossibleBarcodesAmount("r??"),
                solution.calculatePossibleBarcodes("r??").size());

        assertEquals(
                solution.calculatePossibleBarcodesAmount("???"),
                solution.calculatePossibleBarcodes("???").size());

        assertEquals(
                solution.calculatePossibleBarcodesAmount("??v??"),
                solution.calculatePossibleBarcodes("??v??").size());
    }

    @Test
    public void shouldCalculatePossibleBarcodes() {
        assertEquals(
                Set.of("rgb"),
                solution.calculatePossibleBarcodes("rgb"));

        assertEquals(
                Set.of("rgr", "rgo", "rgy", "rgg", "rgb", "rgv"),
                solution.calculatePossibleBarcodes("rg?"));

        assertEquals(
                Set.of("rgr", "rgo", "rgy", "rgg", "rgb", "rgv",
                        "ogr", "ogo", "ogy", "ogg", "ogb", "ogv",
                        "ygr", "ygo", "ygy", "ygg", "ygb", "ygv",
                        "ggr", "ggo", "ggy", "ggg", "ggb", "ggv",
                        "bgr", "bgo", "bgy", "bgg", "bgb", "bgv",
                        "vgr", "vgo", "vgy", "vgg", "vgb", "vgv"),
                solution.calculatePossibleBarcodes("?g?"));
    }

    @Test
    public void shouldEvaluateRepeats() {
        assertTrue(solution.repeats("abcabc", "abc"));
        assertTrue(solution.repeats("abcabca", "abc"));
        assertTrue(solution.repeats("ab??bc", "abc"));
        assertTrue(solution.repeats("??????", "abc"));

        assertFalse(solution.repeats("abcabc", "avc"));
        assertFalse(solution.repeats("abcabca", "avc"));
        assertFalse(solution.repeats("ab??bc", "avc"));
        assertFalse(solution.repeats("?b????", "avc"));
    }

    @Test
    public void shouldEvaluateExampleBarcodes() {
        assertEquals(
                3,
                solution.evaluateBarcode("rgbrgbrgbr"));

        assertEquals(
                2,
                solution.evaluateBarcode("?rv"));

        assertEquals(
                5,
                solution.evaluateBarcode("o??v???y"));

        assertEquals(
                4,
                solution.evaluateBarcode("??bg?v??"));

        assertEquals(
                1,
                solution.evaluateBarcode("??b?????"));

        assertEquals(
                1,
                solution.evaluateBarcode("???"));
    }

    @Test
    public void evaluateInputs() {
        printEvaluatedInput(solution, PART_ONE, PART_ONE_EXAMPLE);
        printEvaluatedInput(solution, PART_ONE, INPUT);

        printEvaluatedInput(solution, PART_TWO, PART_TWO_EXAMPLE);
        printEvaluatedInput(solution, PART_TWO, INPUT);
    }

    @Test
    public void shouldPassPartOneExample() {
        assertEquals(
                16L,
                solution.evaluatePartOne(PART_ONE_EXAMPLE));
    }

    @Test
    public void shouldPassPartOneInput() {
        assertEquals(
                7936L,
                solution.evaluatePartOne(INPUT));
    }

    @Test
    public void shouldPassPartTwoExample() {
        assertEquals(
                0L,
                solution.evaluatePartTwo(PART_ONE_EXAMPLE));
    }

    @Test
    public void shouldPassPartTwoInput() {
        assertEquals(
                0L,
                solution.evaluatePartTwo(INPUT));
    }
}
