package com.adventofcode.year2026.day2;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day2 {

    public static long solve(String input) {
        String pattern = "roygbv";
        String path = pattern.repeat(input.length());

        long distance = 0;
        int currentPosition = 0;

        char[] commands = input.toCharArray();
        for (int i = 0; i < commands.length; i++) {
            int commandPosition = path.indexOf(commands[i], currentPosition + 1);
            distance += (commandPosition - currentPosition);
            currentPosition = commandPosition;
        }

        return distance;
    }

    public static long solve2(List<String> input) {
        Map<String, Integer> items = new HashMap<>();
        return 0L;
    }
}
