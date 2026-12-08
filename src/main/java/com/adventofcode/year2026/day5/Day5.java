package com.adventofcode.year2026.day5;

import java.util.ArrayList;
import java.util.List;

public class Day5 {

    public static long solve(String input) {
        List<String> commands = getCommands(input);

        List<Long> results = new ArrayList<>();
        results.add(0L);

        int count = 0;
        int limit = 3;
        while (count < limit) {
            pressCommand(results, commands, false);
            count++;
        }

        return results.stream().reduce(0L, Long::sum);
    }

    public static long solve2(String input) {
        List<String> commands = getCommands(input);

        List<Long> results = new ArrayList<>();
        results.add(0L);

        int countBefore = 1;
        int countAfter = -1;

        do {
            countBefore = results.size();
            pressCommand(results, commands, true);
            countAfter = results.size();
        } while (countBefore != countAfter);

        return results.stream().reduce(0L, Long::sum);
    }

    private static List<String> getCommands(String input) {
        List<String> commands = new ArrayList<>();
        if (input.indexOf('[') == -1) {
            return commands;
        }

        int i = 0;
        while (i < input.length()) {

            int nextCommandStart = input.indexOf('[', i);
            int nextCommandEnd = input.indexOf(']', i);
            String command = input.substring(nextCommandStart, nextCommandEnd + 1);
            commands.add(command);

            i = nextCommandEnd + 1;
        }

        return commands;
    }

    private static long applyCommand(long currentValue, String command, boolean skipOver4Digits) {
        if (command.contains("bksp")) {
            String value = String.valueOf(currentValue);
            if (value.length() == 1) {
                return 0;
            }
            return Long.parseLong(value.substring(0, value.length() - 1));
        }
        if (command.contains("oct")) {
            long result = Long.parseLong(Long.toOctalString(currentValue));
            if (skipOver4Digits && String.valueOf(result).length() > 4) {
                return currentValue;
            }
            return result;
        }
        if (command.contains("->")) {
            String firstOperator = command.substring(command.indexOf("[") + 1, command.indexOf("->"));
            String secondOperator = command.substring(command.indexOf("->") + 2, command.indexOf("]"));
            return Long.parseLong(String.valueOf(currentValue).replace(firstOperator, secondOperator));
        }
        if (command.contains("/")) {
            long value = Long.parseLong(command.substring(command.indexOf("[/") + 2, command.indexOf("]")));
            return currentValue / value;
        }
        if (command.contains("*")) {
            long value = Long.parseLong(command.substring(command.indexOf("[*") + 2, command.indexOf("]")));
            long result = currentValue * value;
            if (skipOver4Digits && String.valueOf(result).length() > 4) {
                return currentValue;
            }
            return result;
        }

        long value = Long.parseLong(command.substring(command.indexOf("[") + 1, command.indexOf("]")));
        if (value == 0) {
            return value;
        }
        long result = Long.parseLong(String.valueOf(currentValue) + String.valueOf(value));
        if (skipOver4Digits && String.valueOf(result).length() > 4) {
            return currentValue;
        }
        return result;
    }

    private static void pressCommand(List<Long> results, List<String> commands, boolean skipOver4Digits) {
        List<Long> copyOfResults = List.copyOf(results);
        for (Long currentValue : copyOfResults) {
            for (String command : commands) {
                long newValue = applyCommand(currentValue, command, skipOver4Digits);
                if (!results.contains(newValue)) {
                    results.add(newValue);
                }
            }
        }
    }
}
