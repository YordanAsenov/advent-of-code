package com.adventofcode.year2026.day2;

public class Day2 {

    public static long solve(String input) {
        String pattern = "roygbv";
        String path = pattern.repeat(2);

        int distance = 0;
        int currentPosition = 0;

        char[] commands = input.toCharArray();
        for (char command : commands) {
            int commandPosition = path.indexOf(command, currentPosition + 1);
            distance += (commandPosition - currentPosition);
            currentPosition = (distance % 6);
        }

        return distance;
    }

    public static long solve2(String input) {
        String pattern = "roygbv";
        String path = pattern.repeat(2);

        int distance = 0;
        int currentPosition = 0;

        while (!input.isEmpty()) {
            int index = maxDistance(currentPosition, input);
            int commandPosition = path.indexOf(input.charAt(index), currentPosition + 1);
            distance += (commandPosition - currentPosition);
            currentPosition = (distance % 6);
            input = removeChar(index, input);
        }

        return distance;
    }

    private static String removeChar(int index, String input) {
        StringBuilder sb = new StringBuilder(input);
        sb.deleteCharAt(index);
        return sb.toString();
    }

    private static int maxDistance(int currentPosition, String input) {
        String path = "roygbv".repeat(2);

        int max = 0;
        int index = -1;

        char[] commands = input.toCharArray();
        for (int i = 0; i < commands.length; i++) {
            int commandPosition = path.indexOf(commands[i], currentPosition + 1);
            int distance = (commandPosition - currentPosition);
            if (distance > max) {
                max = distance;
                index = i;
            }
        }

        return index;
    }
}
