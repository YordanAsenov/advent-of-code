package com.adventofcode.year2026.day4;

import java.util.ArrayList;
import java.util.List;

public class Day4 {

    public static long solve(List<String> input) {
        long total = 0;

        for (String row : input) {
            String candidates = getCandidates(row);
            if (candidates.isEmpty() || candidates.length() == 1) {
                total++;
                continue;
            }

            List<String> combinations = generateCombinations(row, candidates);
            total += getMinimum(combinations);
        }

        return total;
    }

    public static long solve2(List<String> input) {
        return solve(input);
    }

    private static String getCandidates(String input) {
        String candidates = "";
        String str = input.replace("?", "");

        for (int i = 0; i < str.length(); i++) {
            if (!candidates.contains("" + str.charAt(i))) {
                candidates += ("" + str.charAt(i));
            }
        }
        return candidates;
    }

    public static List<String> generateCombinations(String pattern, String candidates) {
        List<String> result = new ArrayList<>();
        if (pattern == null || candidates == null) {
            return result;
        }

        int index = pattern.indexOf('?');
        if (index == -1) {
            result.add(pattern);
            return result;
        }

        for (int i = 0; i < candidates.length(); i++) {
            char current = candidates.charAt(i);
            String nextPattern = pattern.substring(0, index) + current + pattern.substring(index + 1);
            result.addAll(generateCombinations(nextPattern, candidates));
        }

        return result;
    }

    private static boolean validSequence(String row, String sequence) {
        int i = 0;
        int j = 0;

        while (i < row.length()) {
            if (row.charAt(i) != sequence.charAt(j)) {
                return false;
            }

            i++;
            j++;

            if (j == sequence.length()) {
                j = 0;
            }
        }
        return true;
    }

    private static int getMinimum(List<String> combinations) {
        int min = -1;

        for (String pattern : combinations) {
            int i = 0;
            while (i < pattern.length()) {
                String substr = pattern.substring(0, i + 1);

                if (validSequence(pattern, substr)) {
                    if (min == -1 || substr.length() < min) {
                        min = substr.length();
                    }
                }

                if (min != -1 && i >= min) {
                    break;
                }

                i++;
            }
        }

        return min;
    }
}
