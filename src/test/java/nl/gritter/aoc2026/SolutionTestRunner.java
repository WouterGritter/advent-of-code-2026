package nl.gritter.aoc2026;

import java.util.function.BiFunction;
import nl.gritter.aoc2026.solution.Solution;
import nl.gritter.aoc2026.solution.input.SolutionInput;

public class SolutionTestRunner {

    private SolutionTestRunner() {
    }

    public enum SolutionPart {

        PART_ONE("part one", Solution::evaluatePartOne),
        PART_TWO("part two", Solution::evaluatePartTwo);

        private final String label;
        private final BiFunction<Solution, SolutionInput, Long> solutionMethod;

        SolutionPart(String label, BiFunction<Solution, SolutionInput, Long> solutionMethod) {
            this.label = label;
            this.solutionMethod = solutionMethod;
        }

        public String label() {
            return label;
        }

        public BiFunction<Solution, SolutionInput, Long> solutionMethod() {
            return solutionMethod;
        }
    }

    public static void printEvaluatedInput(Solution solution, SolutionPart part, SolutionInput input) {
        System.out.printf(
                "Solution '%s' with input '%s' produced output for %s: %d%n",
                solution.name(),
                input.label(),
                part.label(),
                part.solutionMethod().apply(solution, input)
        );
    }
}
