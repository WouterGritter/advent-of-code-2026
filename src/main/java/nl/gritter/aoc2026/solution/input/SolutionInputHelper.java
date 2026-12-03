package nl.gritter.aoc2026.solution.input;

import java.util.ArrayList;
import java.util.List;

public class SolutionInputHelper {

    private SolutionInputHelper() {
    }

    public static List<SolutionInput> split(SolutionInput input, String spliteratorLine) {
        List<SolutionInput> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        input.lines().forEach(line -> {
            if (line.equals(spliteratorLine)) {
                String label = input.label() + " #" + (result.size() + 1);
                result.add(new StringSolutionInput(label, current.toString()));
                current.setLength(0);
                return;
            }

            current.append(line);
            current.append('\n');
        });

        if (!current.isEmpty()) {
            String label = input.label() + " #" + (result.size() + 1);
            result.add(new StringSolutionInput(label, current.toString()));
        }

        return result;
    }
}
