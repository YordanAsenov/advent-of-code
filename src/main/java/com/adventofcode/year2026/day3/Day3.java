package com.adventofcode.year2026.day3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Day3 {

    public record Position(int x, int y) {}

    public record Square(List<Position> p) {}

    private static List<Position> getTrees(List<String> input) {
        List<Position> trees = new ArrayList<>();
        for (int i = 0; i < input.size(); i++) {
            String row = input.get(i);
            for (int j = 0; j < row.length(); j++) {
                if (row.charAt(j) == '#') {
                    trees.add(new Position(j, i));
                }
            }
        }
        return trees;
    }

    public static long solve(List<String> input) {
        List<Position> trees = getTrees(input);

        List<Square> squares = new ArrayList<>();
        for (int i = 0; i < trees.size(); i++) {
            var t1 = trees.get(i);

            for (int j = 0; j < trees.size(); j++) {
                var t2 = trees.get(j);
                if (t1 == t2) {
                    continue; // skip
                }

                // check same row
                if (t1.y == t2.y) {
                    var distance = Math.abs(t2.x - t1.x);

                    var t3 = new Position(t1.x, t1.y + distance);
                    var t4 = new Position(t2.x, t2.y + distance);

                    if (trees.contains(t3) && trees.contains(t4)) {
                        ArrayList<Position> angles = new ArrayList<>();
                        angles.add(t1);
                        angles.add(t2);
                        angles.add(t3);
                        angles.add(t4);
                        angles.sort(Comparator.comparingInt(Position::x)
                                .thenComparingInt(Position::y));

                        var newSquare = new Square(angles);
                        if (!squares.contains(newSquare)) {
                            squares.add(newSquare);
                        }
                    }
                }

                // check same column
                if (t1.x == t2.x) {
                    var distance = Math.abs(t2.y - t1.y);

                    var t3 = new Position(t1.x + distance, t1.y);
                    var t4 = new Position(t2.x + distance, t2.y);

                    if (trees.contains(t3) && trees.contains(t4)) {
                        ArrayList<Position> angles = new ArrayList<>();
                        angles.add(t1);
                        angles.add(t2);
                        angles.add(t3);
                        angles.add(t4);
                        angles.sort(Comparator.comparingInt(Position::x)
                                .thenComparingInt(Position::y));

                        var newSquare = new Square(angles);
                        if (!squares.contains(newSquare)) {
                            squares.add(newSquare);
                        }
                    }
                }
            }
        }

        return squares.size();
    }

    public static long solve2(List<String> input) {
        List<Position> trees = getTrees(input);

        List<Square> squares = new ArrayList<>();
        for (int i = 0; i < trees.size(); i++) {
            var t1 = trees.get(i);

            for (int j = 0; j < trees.size(); j++) {
                var t2 = trees.get(j);
                if (t1 == t2) {
                    continue; // skip
                }

                // check same row
                if (t1.y == t2.y) {
                    var distance = Math.abs(t2.x - t1.x);

                    var t3 = new Position(t1.x, t1.y + distance);
                    var t4 = new Position(t2.x, t2.y + distance);

                    if (trees.contains(t3) && trees.contains(t4)) {
                        ArrayList<Position> angles = new ArrayList<>();
                        angles.add(t1);
                        angles.add(t2);
                        angles.add(t3);
                        angles.add(t4);
                        angles.sort(Comparator.comparingInt(Position::x)
                                .thenComparingInt(Position::y));

                        var newSquare = new Square(angles);
                        if (!squares.contains(newSquare)) {
                            squares.add(newSquare);
                        }
                    }
                }

                // check same column
                if (t1.x == t2.x) {
                    var distance = Math.abs(t2.y - t1.y);

                    var t3 = new Position(t1.x + distance, t1.y);
                    var t4 = new Position(t2.x + distance, t2.y);

                    if (trees.contains(t3) && trees.contains(t4)) {
                        ArrayList<Position> angles = new ArrayList<>();
                        angles.add(t1);
                        angles.add(t2);
                        angles.add(t3);
                        angles.add(t4);
                        angles.sort(Comparator.comparingInt(Position::x)
                                .thenComparingInt(Position::y));

                        var newSquare = new Square(angles);
                        if (!squares.contains(newSquare)) {
                            squares.add(newSquare);
                        }
                    }
                }

                // row and column didn't match
                var dx = Math.abs(t2.x - t1.x);
                var dy = Math.abs(t2.y - t1.y);

                var t3 = new Position(t1.x - dy, t1.y - dx);
                var t4 = new Position(t2.x - dy, t2.y - dx);
                boolean sq1NotEqual =
                        !t2.equals(t3) &&
                        !t3.equals(t4) &&
                        !t4.equals(t1) &&
                        !t1.equals(t3) &&
                        !t2.equals(t4);

                boolean isSquare = Math.abs(t4.y - t1.y) == Math.abs(t3.x - t2.x);

                if (trees.contains(t3) && trees.contains(t4) && sq1NotEqual && isSquare) {
                    ArrayList<Position> angles = new ArrayList<>();
                    angles.add(t1);
                    angles.add(t2);
                    angles.add(t3);
                    angles.add(t4);
                    angles.sort(Comparator.comparingInt(Position::x)
                            .thenComparingInt(Position::y));

                    var newSquare = new Square(angles);
                    if (!squares.contains(newSquare)) {
                        squares.add(newSquare);
                    }
                }
            }
        }

        return squares.size();
    }
}
