package nl.gritter.aoc2026.day4;

import static java.lang.Math.multiplyExact;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import nl.gritter.aoc2026.solution.Solution;
import nl.gritter.aoc2026.solution.input.SolutionInput;

/**
 * Solution to Advent of Code 2026 <a href="https://adventofcode.com/2026/day/4">day 4</a>.
 */
public class PerilousPierSolution implements Solution {

    public static final char[] COLORS = new char[] {
            'r', // red
            'o', // orange
            'y', // yellow
            'g', // green
            'b', // blue
            'v'  // violet
    };

    @Override
    public long evaluatePartOne(SolutionInput input) {
        return input.lines()
                .mapToLong(this::evaluateBarcode)
                .sum();
    }

    @Override
    public long evaluatePartTwo(SolutionInput input) {
        return 0;
    }

    public long evaluateBarcode(String barcode) {
        for (int substringLength = 1; substringLength <= barcode.length(); substringLength++) {
            String barcodeSubstring = barcode.substring(0, substringLength);
            Set<String> possibleRepeats = calculatePossibleBarcodes(barcodeSubstring);
            for (String repeating : possibleRepeats) {
                if (repeats(barcode, repeating)) {
                    return substringLength;
                }
            }
        }

        throw new IllegalStateException();
    }

    public Set<String> calculatePossibleBarcodes(String input) {
        Set<String> result = new HashSet<>();
        calculatePossibleBarcodes(new StringBuilder(input), 0, result);
        return result;
    }

    private void calculatePossibleBarcodes(StringBuilder barcode, int index, Set<String> possibleBarcodes) {
        if (index >= barcode.length()) {
            // overflow
            possibleBarcodes.add(barcode.toString());
            return;
        }

        char chr = barcode.charAt(index);
        if (chr != '?') {
            calculatePossibleBarcodes(barcode, index + 1, possibleBarcodes);
        } else {
            for (char replacement : COLORS) {
                barcode.setCharAt(index, replacement);
                calculatePossibleBarcodes(barcode, index + 1, possibleBarcodes);
            }
            barcode.setCharAt(index, '?'); // restore, but do we need this?
        }
    }

    public long calculatePossibleBarcodesAmount(String input) {
        long amount = 1;
        for (char c : input.toCharArray()) {
            if (c == '?') {
                amount = multiplyExact(amount, COLORS.length);
            }
        }

        return amount;
    }

    public boolean repeats(StringBuilder barcode, int repeatingLength) {
        if (repeatingLength == 0) {
            return false;
        }

        for (int barcodeIndex = 0; barcodeIndex < barcode.length(); barcodeIndex++) {
            char barcodeChr = barcode.charAt(barcodeIndex);

            int repeatingIndex = barcodeIndex % repeatingLength;
            char repeatingChr = barcode.charAt(repeatingIndex);

            if (repeatingChr == '?') {
                throw new IllegalArgumentException("'?' unexpected in repeating string");
            }

            if (barcodeChr != '?' && barcodeChr != repeatingChr) {
                return false;
            }
        }

        return true;
    }

    public boolean repeats(String barcode, String repeating) {
        for (int barcodeIndex = 0; barcodeIndex < barcode.length(); barcodeIndex++) {
            char barcodeChr = barcode.charAt(barcodeIndex);

            int repeatingIndex = barcodeIndex % repeating.length();
            char repeatingChr = repeating.charAt(repeatingIndex);

            if (repeatingChr == '?') {
                throw new IllegalArgumentException("'?' unexpected in repeating string");
            }

            if (barcodeChr != '?' && barcodeChr != repeatingChr) {
                return false;
            }
        }

        return true;
    }

    @Override
    public String name() {
        return "Day 4: Perilous Pier";
    }
}
