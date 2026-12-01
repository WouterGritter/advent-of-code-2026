package nl.gritter.aoc2026;

import java.io.InputStream;

public class SolutionTestHelper {

    private SolutionTestHelper() {
    }

    public static void printEvaluatedInput(Solution solution, String inputLabel, InputStream input) {
        System.out.printf(
                "Solution '%s' with input '%s' produced output: %d%n",
                solution.name(),
                inputLabel,
                solution.evaluate(input)
        );
    }
}
