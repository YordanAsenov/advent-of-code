package com.adventofcode.year2026;

import com.adventofcode.year2026.day5.Day5;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day5Test {
    @Test
    void solveFirstPartExample() throws IOException {
        String input = Files.readString(Path.of("src/test/resources/input/2026/Day5/first-example.txt"));
        long result = Day5.solve(input);
        assertEquals(4268, result);
    }

    @Test
    void solveFirstPartPuzzle() throws IOException {
        String input = Files.readString(Path.of("src/test/resources/input/2026/Day5/first-puzzle.txt"));
        long result = Day5.solve(input);
        assertEquals(29224, result);
    }

    @Test
    void solveSecondPartExample() throws IOException {
        String input = Files.readString(Path.of("src/test/resources/input/2026/Day5/second-example.txt"));
        long result = Day5.solve2(input);
        assertEquals(35332647, result);
    }

    @Test
    void solveSecondPartPuzzle() throws IOException {
        String input = Files.readString(Path.of("src/test/resources/input/2026/Day5/second-puzzle.txt"));
        long result = Day5.solve2(input);
        assertEquals(38184659, result);
    }
}
