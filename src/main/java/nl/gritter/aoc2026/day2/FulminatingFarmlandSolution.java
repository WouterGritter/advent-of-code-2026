package nl.gritter.aoc2026.day2;

import static java.util.Collections.unmodifiableMap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import nl.gritter.aoc2026.solution.Solution;
import nl.gritter.aoc2026.solution.input.SolutionInput;

/**
 * Solution to Advent of Code 2026 <a href="https://adventofcode.com/2026/day/1">day 2</a>.
 */
public class FulminatingFarmlandSolution implements Solution {

    private static final List<Character> DEFAULT_WAYPOINT_COLORS = List.of(
            'r', // red
            'o', // orange
            'y', // yellow
            'g', // green
            'b', // blue
            'v'  // violet
    );

    private static <T> Map<T, Integer> buildIndices(List<T> list) {
        Map<T, Integer> indices = HashMap.newHashMap(list.size());
        for (int i = 0; i < list.size(); i++) {
            T t = list.get(i);
            boolean existed = indices.put(t, i) != null;

            if (existed) {
                throw new IllegalArgumentException("List must only contain unique elements");
            }
        }

        return unmodifiableMap(indices);
    }

    private final List<Character> waypointColors;
    private final Map<Character, Integer> waypointColorIndices;

    public FulminatingFarmlandSolution() {
        this(DEFAULT_WAYPOINT_COLORS);
    }

    public FulminatingFarmlandSolution(List<Character> waypointColors) {
        this.waypointColors = waypointColors;
        this.waypointColorIndices = buildIndices(waypointColors);
    }

    @Override
    public long evaluatePartOne(SolutionInput input) {
        return evaluate(input.characters().toList());
    }

    @Override
    public long evaluatePartTwo(SolutionInput input) {
        List<Character> rearranged = arrangeForMaximumDistance(input.characters().toList());
        return evaluate(rearranged);
    }

    private long evaluate(List<Character> input) {
        int position = 0;

        for (Character next : input) {
            char current = waypointAt(position);

            int distance = distance(current, next);
            position += distance;
        }

        return position;
    }

    @Override
    public String name() {
        return "Day 2: Fulminating Farmland";
    }

    private List<Character> arrangeForMaximumDistance(List<Character> input) {
        Map<Character, Integer> frequency = HashMap.newHashMap(waypointColors.size());
        for (Character charr : input) {
            frequency.merge(charr, 1, Integer::sum);
        }

        List<Character> output = new ArrayList<>(input.size());
        for (int i = waypointColors.size(); i > 0; i--) {
            char charr = waypointAt(i);
            int count = frequency.getOrDefault(charr, 0);
            for (int j = 0; j < count; j++) {
                output.add(charr);
            }
        }

        return output;
    }
    
    private char waypointAt(int position) {
        return waypointColors.get(position % waypointColors.size());
    }

    private int distance(char from, char to) {
        Integer fromIndex = waypointColorIndices.get(from);
        if (fromIndex == null) {
            throw new IllegalArgumentException("Invalid from character '" + from + "'");
        }

        Integer toIndex = waypointColorIndices.get(to);
        if (toIndex == null) {
            throw new IllegalArgumentException("Invalid to character '" + to + "'");
        }

        int distance = toIndex - fromIndex;
        return distance > 0 ? distance : distance + waypointColors.size();
    }
}
