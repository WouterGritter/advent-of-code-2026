package nl.gritter.aoc2026.solution.input;

import static java.nio.charset.StandardCharsets.UTF_8;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.stream.Stream;

public class StringSolutionInput implements SolutionInput {

    private final String label;
    private final String input;

    public StringSolutionInput(String label, String input) {
        this.label = label;
        this.input = input;
    }

    @Override
    public String label() {
        return label;
    }

    @Override
    public InputStream inputStream() {
        return new ByteArrayInputStream(input.getBytes(UTF_8));
    }

    @Override
    public Stream<String> lines() {
        return Arrays.stream(input.split("\n"));
    }

    @Override
    public Stream<Character> characters() {
        return input.chars().mapToObj(c -> (char) c);
    }
}
