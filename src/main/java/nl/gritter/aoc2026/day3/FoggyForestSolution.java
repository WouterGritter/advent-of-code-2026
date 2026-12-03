package nl.gritter.aoc2026.day3;

import static java.util.Collections.unmodifiableSet;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import nl.gritter.aoc2026.solution.Solution;
import nl.gritter.aoc2026.solution.input.SolutionInput;

/**
 * Solution to Advent of Code 2026 <a href="https://adventofcode.com/2026/day/3">day 3</a>.
 */
public class FoggyForestSolution implements Solution {

    private static final char OCCUPIED = '#';
    private static final char EMPTY = '.';

    @Override
    public long evaluatePartOne(SolutionInput input) {
        Grid grid = Grid.parse(input);

        long squares = 0;
        for (int y = 0; y < grid.height(); y++) {
            for (int x = 0; x < grid.width(); x++) {
                squares += calculateCompletedSquares(grid, x, y);
            }
        }

        return squares;
    }

    @Override
    public long evaluatePartTwo(SolutionInput input) {
        Grid grid = Grid.parse(input);

        // You probably don't need to keep track of all discovered squares if you're a bit smarter
        // about the checks in calculateCompletedSquaresRotated, but for the problem's input size,
        // this works just fine to dedup the discovered squares!
        //
        // Square#equals only ever returns true in the tests when the ordering shift (di) is 1. This
        // is just an observation, but it's probably the case that rotated squares will only ever be
        // equal with a shift in the point sequence of 1, checking this before ever considering a square
        // valid may be trivial, which means keeping track of all squares isn't needed anymore.
        Set<Square> squares = new HashSet<>();

        for (int y = 0; y < grid.height(); y++) {
            for (int x = 0; x < grid.width(); x++) {
                calculateCompletedSquaresRotated(grid, x, y, squares);
            }
        }

        return squares.size();
    }

    private int calculateCompletedSquares(Grid grid, int sx, int sy) {
        if (!grid.occupied(sx, sy)) { // top left
            return 0;
        }

        int squares = 0;

        for (int y = sy + 1; y < grid.height(); y++) {
            if (grid.occupied(sx, y)) { // bottom left
                // hit! we have:
                // - top left (sx, sy)
                // - bottom left (sx, sy + square_size) (square_size = y - sy)
                // now check:
                // - bottom right (sx + square_size, sy + square_size)
                // - top right (sx + square_size, sy)
                int squareSize = y - sy;
                if (grid.occupied(sx + squareSize, sy + squareSize) // bottom right
                        && grid.occupied(sx + squareSize, sy)) { // top right
                    squares++;
                }
            }
        }

        return squares;
    }

    private void calculateCompletedSquaresRotated(Grid grid, int sx, int sy, Set<Square> squares) {
        if (!grid.occupied(sx, sy)) { // top left
            return;
        }

        for (int y = sy; y < grid.height(); y++) {
            for (int x = sx; x < grid.width(); x++) {
                if (y == sy && x == sx) {
                    continue;
                }

                if (grid.occupied(x, y)) { // top right
                    int dx = x - sx;
                    int dy = y - sy;

                    if (grid.occupied(x - dy, y + dx) // bottom right
                            && grid.occupied((x - dy) - dx, (y + dx) - dy)) { // bottom left
                        squares.add(new Square(
                                sx, sy,
                                x, y,
                                x - dy, y + dx,
                                (x - dy) - dx, (y + dx) - dy
                        ));
                    }
                }
            }
        }
    }

    @Override
    public String name() {
        return "Day 3: Foggy Forest";
    }

    /**
     * A square with four points that can be checked for equality ({@link #hashCode()} and {@link #equals(Object)})
     * against other squares. When checked for equality, the order of the points matter, but they may be shifted against
     * each other.
     * For example, squares with shifted points are considered equal:
     * - A, B, C, D
     * - B, C, D, A
     * - C, D, A, B
     * - D, A, B, C
     * But if the order isn't maintained, the squares are NOT equal.
     * The hashcode is calculated from a set of the points. This means hashes may collide if the set of
     * all points are equal, even when they don't have a (shifted) equal order (which is fine).
     */
    private static class Square {

        private final List<Point> points;
        private final int hash;

        private Square(int ax, int ay, int bx, int by, int cx, int cy, int dx, int dy) {
            this.points = List.of(
                    new Point(ax, ay),
                    new Point(bx, by),
                    new Point(cx, cy),
                    new Point(dx, dy)
            );

            this.hash = new HashSet<>(points).hashCode();
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Square square = (Square) o;

            // fast-track; hash is pre-computed anyway
            if (this.hash != square.hash) {
                return false;
            }

            for (int di = 0; di < points.size(); di++) {
                boolean matches = true;
                for (int i = 0; i < points.size(); i++) {
                    Point self = this.points.get(i);
                    Point other = square.points.get((i + di) % points.size());
                    if (!self.equals(other)) {
                        matches = false;
                        break;
                    }
                }

                if (matches) {
                    // always '1' in FoggyForestSolutionTest's tests.
                    // System.out.println("di = " + di);
                    return true;
                }
            }

            return false;
        }

        @Override
        public int hashCode() {
            return hash;
        }
    }

    private record Point(int x, int y) {
    }

    private static class Grid {

        private final int width;
        private final int height;
        private final Set<Point> occupied;

        private Grid(int width, int height, Set<Point> occupied) {
            this.width = width;
            this.height = height;
            this.occupied = occupied;
        }

        public int width() {
            return width;
        }

        public int height() {
            return height;
        }

        public boolean occupied(int x, int y) {
            return occupied(new Point(x, y));
        }

        // Performs no bounds check (out of bounds -> false)
        public boolean occupied(Point point) {
            return occupied.contains(point);
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder((width + 1) * height - 1);
            for (int y = 0; y < height(); y++) {
                for (int x = 0; x < width(); x++) {
                    if (occupied(x, y)) {
                        sb.append(OCCUPIED);
                    } else {
                        sb.append(EMPTY);
                    }
                }
                sb.append('\n');
            }

            return sb.toString();
        }

        public static Grid parse(SolutionInput input) {
            int width = 0;
            int height = 0;
            Set<Point> occupied = new HashSet<>();

            Iterator<String> linesIt = input.lines().iterator();
            while (linesIt.hasNext()) {
                String line = linesIt.next();
                if (line.isEmpty()) {
                    continue;
                }

                if (width == 0) {
                    width = line.length();
                } else if (width != line.length()) {
                    throw new IllegalStateException("Line lengths don't match.");
                }

                height++;

                for (int i = 0; i < line.length(); i++) {
                    char ch = line.charAt(i);

                    boolean tileOccupied = switch (ch) {
                        case OCCUPIED -> true;
                        case EMPTY -> false;
                        default -> throw new IllegalStateException("Invalid character '" + ch + "'");
                    };

                    if (tileOccupied) {
                        int x = i;
                        int y = height - 1;
                        occupied.add(new Point(x, y));
                    }
                }
            }

            return new Grid(width, height, unmodifiableSet(occupied));
        }
    }
}
