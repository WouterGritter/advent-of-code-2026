package nl.gritter.aoc2026.solution.input;

import static java.nio.charset.StandardCharsets.UTF_8;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.stream.Stream;

public class ResourceSolutionInput implements SolutionInput {

    private static final String RESOURCE_EXTENSION = ".txt";

    private final String label;
    private final String resourceName;
    private final Class<?> lookupClass;

    public ResourceSolutionInput(String label, Class<?> lookupClass) {
        this(label, label + RESOURCE_EXTENSION, lookupClass);
    }

    public ResourceSolutionInput(String label, String resourceName, Class<?> lookupClass) {
        this.label = label;
        this.resourceName = resourceName;
        this.lookupClass = lookupClass;
    }

    @Override
    public String label() {
        return label;
    }

    @Override
    public InputStream inputStream() {
        return lookupClass.getResourceAsStream(resourceName);
    }

    @Override
    public Stream<String> lines() {
        return new BufferedReader(new InputStreamReader(inputStream(), UTF_8)).lines();
    }
}
