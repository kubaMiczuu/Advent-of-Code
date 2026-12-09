package adventofcode2026.day06;

import common.InputReader;

import java.io.File;
import java.util.*;

public class Day6 {
    public static void main(String[] args) {
        File fileInput = new File("src/main/resources/adventofcode2026/day06/puzzle.txt");
        Map<String, Set<String>> adjecencyMap = InputReader.getAdjecencyMap(fileInput);

        part1(adjecencyMap);
        part2(adjecencyMap);
    }

    private static void part1(Map<String, Set<String>> adjecencyMap) {

        SequencedSet<String> visited = new LinkedHashSet<>();
        Queue<String> queue = new ArrayDeque<>();

        for(Map.Entry<String, Set<String>> entry : adjecencyMap.entrySet()) {
            String key = entry.getKey();
            Set<String> value = entry.getValue();
            if(value.size() < 4) {
                queue.add(key);
                visited.add(key);
            }
        }

        while(!queue.isEmpty()) {
            String key = queue.poll();
            Set<String> neighbors = adjecencyMap.get(key);

            for(String neighbor : neighbors) {
                if(!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        System.out.println(visited.getLast());
    }

    private static void part2(Map<String, Set<String>> adjecencyMap) {
        int gridSize = (int) Math.sqrt(adjecencyMap.size());
        String[][] grid = new String[gridSize][gridSize];
        SequencedSet<String> visited = new LinkedHashSet<>();

        for(Map.Entry<String, Set<String>> entry : adjecencyMap.entrySet()) {
            String key = entry.getKey();
            Set<String> value = entry.getValue();
            if(value.size() == 2) {
                visited.add(key);
                grid[0][0] = key;
                break;
            }
        }

        for(int j = 1; j < gridSize; j++) {
            int i = 0;

            String current = grid[i][j-1];
            Set<String> neighbors = adjecencyMap.get(current);
            for(String neighbor : neighbors) {
                if(!visited.contains(neighbor) && adjecencyMap.get(neighbor).size() < 4) {
                    visited.add(neighbor);
                    grid[i][j] = neighbor;
                    break;
                }
            }
        }
        for(int i = 1; i < gridSize; i++) {
            int j = 0;
            String current = grid[i-1][j];
            Set<String> neighbors = adjecencyMap.get(current);
            for(String neighbor : neighbors) {
                if(!visited.contains(neighbor) && adjecencyMap.get(neighbor).size() < 4) {
                    visited.add(neighbor);
                    grid[i][j] = neighbor;
                    break;
                }
            }
        }

        for(int i = 1; i < gridSize; i++) {
            for(int j = 1; j < gridSize; j++) {
                String current = grid[i-1][j];
                Set<String> neighbors = adjecencyMap.get(current);
                for (String neighbor : neighbors) {
                    if (!visited.contains(neighbor) && adjecencyMap.get(grid[i][j-1]).contains(neighbor)) {
                        visited.add(neighbor);
                        grid[i][j] = neighbor;
                        break;
                    }
                }
            }
        }

        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 4; j++) {
                Pos anchor1 = findPos(grid, "1");
                Pos anchor2 = findPos(grid, "2");
                Pos anchor3 = findPos(grid, "3");

                boolean diffCheck1 = (anchor2.col() - anchor1.col()) == 29-47;
                boolean diffCheck2 = (anchor2.row() - anchor1.row()) == 59-30;
                boolean diffCheck3 = (anchor3.col() - anchor1.col()) == 56-47;
                boolean diffCheck4 = (anchor3.row() - anchor1.row()) == 35-30;

                if(diffCheck1 && diffCheck2 && diffCheck3 && diffCheck4) {
                    int offsetX = 47 - anchor1.col();
                    int offsetY = 30 - anchor1.row();

                    Pos posOf2026 = findPos(grid, "2026");
                    int x = posOf2026.col() + offsetX;
                    int y = posOf2026.row() + offsetY;

                    System.out.println(x + " " + y);
                }
                grid = rotate90(grid);
            }
            grid = flip(grid);
        }
    }

    private static Pos findPos(String[][] grid, String id) {
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[i].length; j++) {
                if(grid[i][j].equals(id)) return new Pos(i, j);
            }
        }

        throw new IllegalArgumentException("Given id does not exist in this grid");
    }

    public record Pos(int row, int col) {}

    private static String[][] rotate90(String[][] grid) {
        String[][] rotatedGrid = new String[grid.length][grid[0].length];
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[i].length; j++) {
                rotatedGrid[i][j] = grid[grid.length-1-j][i];
            }
        }
        return rotatedGrid;
    }

    private static String[][] flip(String[][] grid) {
        String[][] flippedGrid = new String[grid.length][grid[0].length];
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[i].length; j++) {
                flippedGrid[i][j] = grid[i][grid[i].length-1-j];
            }
        }
        return flippedGrid;
    }
}
