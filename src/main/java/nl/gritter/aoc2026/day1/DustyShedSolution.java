package nl.gritter.aoc2026.day1;

import static java.util.Comparator.naturalOrder;
import static java.util.Comparator.reverseOrder;
import static java.util.Map.Entry.comparingByValue;
import static java.util.function.Function.identity;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

import java.util.Comparator;
import java.util.Map;
import java.util.stream.Stream;
import nl.gritter.aoc2026.solution.Solution;
import nl.gritter.aoc2026.solution.input.SolutionInput;

/**
 * Solution to Advent of Code 2026 <a href="https://adventofcode.com/2026/day/1">day 1</a>.
 */
public class DustyShedSolution implements Solution {

    @Override
    public long evaluatePartOne(SolutionInput input) {
        return evaluate(input, false);
    }

    @Override
    public long evaluatePartTwo(SolutionInput input) {
        return evaluate(input, true);
    }

    private long evaluate(SolutionInput input, boolean ascend) {
        return sortByFrequency(input.linesAsLongs(), ascend)
                .limit(3)
                .mapToLong(Long::longValue)
                .reduce(1, (a, b) -> a * b);
    }

    /**
     * Returns a stream of a set of every item inside the input (meaning an item occurring more than once in the input
     * will occur only once in the output), sorted by its frequency of occurrence in the input stream (ascending or descending).
     */
    private <T> Stream<T> sortByFrequency(Stream<T> input, boolean ascend) {
        final Comparator<Long> order = ascend ? naturalOrder() : reverseOrder();
        return input.collect(groupingBy(identity(), counting()))
                .entrySet()
                .stream()
                .sorted(comparingByValue(order))
                .map(Map.Entry::getKey);
    }

    @Override
    public String name() {
        return "Day 1: Dusty Shed";
    }
}
