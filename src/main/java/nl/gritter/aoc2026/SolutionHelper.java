package nl.gritter.aoc2026;

import static java.nio.charset.StandardCharsets.UTF_8;

import java.io.InputStream;
import java.util.stream.Stream;
import org.apache.commons.io.IOUtils;

public class SolutionHelper {

    private SolutionHelper() {
    }

    // TODO: For large inputs, this first reads the entire files as a list of lines, and only then returns.
    //  Possibly read to each delimiter and dump to the stream as we go.
    public static Stream<String> readLinesAsStream(InputStream input) {
        return IOUtils.readLines(input, UTF_8).stream();
    }
}
