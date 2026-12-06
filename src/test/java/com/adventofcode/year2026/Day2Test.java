package com.adventofcode.year2026;

import com.adventofcode.year2026.day2.Day2;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day2Test {
    @Test
    void solveFirstPartExample() throws IOException {
        long result = 0;
        result= Day2.solve("roygbv");
        assertEquals(11, result);

        result = Day2.solve("vbgyor");
        assertEquals(30, result);

        result = Day2.solve("vvvvvv");
        assertEquals(35, result);
    }

    @Test
    void solveFirstPartPuzzle() throws IOException {
        String input = Files.readString(Path.of("src/test/resources/input/2026/day2/first-puzzle.txt"));
        long result = Day2.solve(input);
        assertEquals(3963, result);
    }

    @Test
    void solveSecondPartExample() throws IOException {
        List<String> input = Files.readAllLines(Path.of("src/test/resources/input/2026/day2/second-example.txt"));
        long result = Day2.solve2(input);
        assertEquals(193050, result);
    }

    @Test
    void solveSecondPartPuzzle() throws IOException {
        List<String> input = Files.readAllLines(Path.of("src/test/resources/input/2026/day2/second-puzzle.txt"));
        long result = Day2.solve2(input);
        assertEquals(193050, result);
    }
}
