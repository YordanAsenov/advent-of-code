package com.adventofcode.year2026;

import com.adventofcode.year2026.day3.Day3;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day3Test {
    @Test
    void solveFirstPartExample() throws IOException {
        long result = 0;
        List<String> input;

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-1.txt"));
        result = Day3.solve(input);
        assertEquals(1, result);

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-2.txt"));
        result = Day3.solve(input);
        assertEquals(1, result);

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-3.txt"));
        result = Day3.solve(input);
        assertEquals(1, result);

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-4.txt"));
        result = Day3.solve(input);
        assertEquals(1, result);

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-5.txt"));
        result = Day3.solve(input);
        assertEquals(2, result);

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-6.txt"));
        result = Day3.solve(input);
        assertEquals(2, result);

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-7.txt"));
        result = Day3.solve(input);
        assertEquals(2, result);

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-8.txt"));
        result = Day3.solve(input);
        assertEquals(2, result);

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-9.txt"));
        result = Day3.solve(input);
        assertEquals(5, result);

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-10.txt"));
        result = Day3.solve(input);
        assertEquals(30, result);
    }

    @Test
    void solveFirstPartPuzzle() throws IOException {
        List<String> input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/first-puzzle.txt"));
        long result = Day3.solve(input);
        assertEquals(267, result);
    }

    @Test
    void solveSecondPartExample() throws IOException {
        long result = 0;
        List<String> input;

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-11.txt"));
        result = Day3.solve2(input);
        assertEquals(1, result);

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-12.txt"));
        result = Day3.solve2(input);
        assertEquals(1, result);

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-13.txt"));
        result = Day3.solve2(input);
        assertEquals(1, result);

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-14.txt"));
        result = Day3.solve2(input);
        assertEquals(1, result);

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-15.txt"));
        result = Day3.solve2(input);
        assertEquals(6, result);

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-16.txt"));
        result = Day3.solve2(input);
        assertEquals(6, result);

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-17.txt"));
        result = Day3.solve2(input);
        assertEquals(5, result);

        input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/example-18.txt"));
        result = Day3.solve2(input);
        assertEquals(196, result);
    }

    @Test
    void solveSecondPartPuzzle() throws IOException {
        List<String> input = Files.readAllLines(Path.of("src/test/resources/input/2026/day3/second-puzzle.txt"));
        long result = Day3.solve2(input);
        assertEquals(893, result);
    }
}
