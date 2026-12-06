package com.adventofcode.year2026.day1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day1 {

    public static long solve(List<String> input) {
        Map<String, Integer> items = new HashMap<>();
        for (String item : input) {
            items.put(item, items.getOrDefault(item, 0) + 1);
        }
        ArrayList<String> orderedItems = items.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .collect(Collectors.toCollection(ArrayList::new));

        var first = Long.parseLong(orderedItems.get(0));
        var second = Long.parseLong(orderedItems.get(1));
        var third = Long.parseLong(orderedItems.get(2));

        return first * second * third;
    }

    public static long solve2(List<String> input) {
        Map<String, Integer> items = new HashMap<>();
        for (String item : input) {
            items.put(item, items.getOrDefault(item, 0) + 1);
        }
        ArrayList<String> orderedItems = items.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue())
                .map(Map.Entry::getKey)
                .collect(Collectors.toCollection(ArrayList::new));

        var first = Long.parseLong(orderedItems.get(0));
        var second = Long.parseLong(orderedItems.get(1));
        var third = Long.parseLong(orderedItems.get(2));

        return first * second * third;
    }
}
