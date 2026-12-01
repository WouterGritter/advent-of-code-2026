package nl.gritter.aoc2026.day1;

import static java.util.Comparator.comparingInt;
import static nl.gritter.aoc2026.SolutionHelper.readLinesAsStream;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;
import nl.gritter.aoc2026.Solution;

/**
 * Solution to Advent of Code 2026 <a href="https://adventofcode.com/2026/day/1">day 1</a>.
 */
public class DustyShedSolution implements Solution {

    @Override
    public long evaluate(InputStream inputStream) {
        return sortByMostCommon(
                readLinesAsStream(inputStream)
                        .mapToInt(Integer::parseInt))
                .limit(3)
                .reduce(1, (a, b) -> a * b);
    }

    private IntStream sortByMostCommon(IntStream input) {
        return frequencyMap(input)
                .entrySet()
                .stream()
                .sorted(comparingInt(Map.Entry<Integer, Integer>::getValue).reversed())
                .mapToInt(Map.Entry::getKey);
    }

    private Map<Integer, Integer> frequencyMap(IntStream input) {
        Map<Integer, Integer> frequency = new HashMap<>();
        input.forEach(num -> frequency.merge(num, 1, Integer::sum));
        return frequency;
    }

    @Override
    public String name() {
        return "Day 1: Dusty Shed";
    }
}
