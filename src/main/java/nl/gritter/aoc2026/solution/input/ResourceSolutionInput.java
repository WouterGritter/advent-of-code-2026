package nl.gritter.aoc2026.solution.input;

import static java.nio.charset.StandardCharsets.UTF_8;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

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

    @Override
    public Stream<Character> characters() {
        Reader reader = new BufferedReader(new InputStreamReader(inputStream(), UTF_8));

        Spliterator<Character> spliterator = new Spliterators.AbstractSpliterator<>(
                Long.MAX_VALUE, Spliterator.ORDERED | Spliterator.NONNULL) {

            @Override
            public boolean tryAdvance(Consumer<? super Character> action) {
                try {
                    int c = reader.read();
                    if (c == -1) {
                        return false;
                    }
                    action.accept((char) c);
                    return true;
                } catch (IOException e) {
                    throw new UncheckedIOException(e);
                }
            }

            @Override
            public void forEachRemaining(Consumer<? super Character> action) {
                char[] buf = new char[1024];
                try {
                    int n;
                    while ((n = reader.read(buf)) != -1) {
                        for (int i = 0; i < n; i++) {
                            action.accept(buf[i]);
                        }
                    }
                } catch (IOException e) {
                    throw new UncheckedIOException(e);
                }
            }
        };

        return StreamSupport.stream(spliterator, false)
                .onClose(() -> {
                    try {
                        reader.close();
                    } catch (IOException e) {
                        throw new UncheckedIOException(e);
                    }
                });
    }
}
