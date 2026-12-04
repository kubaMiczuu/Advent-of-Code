package adventofcode2026.day03;

import common.InputReader;

import java.io.File;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;


public class Day3 {
    public static void main(String[] args) {
        File fileInput = new File("src/main/resources/adventofcode2026/day03/puzzle.txt");
        List<List<Character>> list = InputReader.get2DimCharacterList(fileInput);

        Map<Integer, List<Integer>> coordinatesMap = new HashMap<>();

        for(int i = 0; i < list.size(); i++) {
            List<Integer> rowTrees = new ArrayList<>();

            for(int j = 0; j < list.get(i).size(); j++) {
                if(list.get(i).get(j) == '#') {
                    rowTrees.add(j);
                }
            }

            coordinatesMap.put(i, rowTrees);
        }

        part1(list, coordinatesMap);
        part2(list, coordinatesMap);
    }

    private static void part1(List<List<Character>> list,  Map<Integer, List<Integer>> coordinatesMap) {

        AtomicInteger countedSquares = new AtomicInteger();

        coordinatesMap.forEach((x, yList) -> {
            for(int i = 0 ; i < yList.size(); i++) {
                int y = yList.get(i);

                for(int j = i + 1 ; j < yList.size(); j++) {
                    int nextY = yList.get(j);

                    int distance = nextY - y;
                    int boundary = list.size();

                    if(x+distance < boundary) {

                        List<Integer> mapRowToCheck = coordinatesMap.get(x+distance);

                        if(mapRowToCheck != null) {
                          if(mapRowToCheck.contains(y)) {
                              if(mapRowToCheck.contains(nextY)) {
                                  countedSquares.getAndIncrement();
                              }
                          }
                        }
                    }
                }
            }
        });

        System.out.println(countedSquares.get());

    }

    private static void part2(List<List<Character>> list,   Map<Integer, List<Integer>> coordinatesMap) {
        Map<Integer, List<int[]>> achievableTreesFromXPoint = new HashMap<>();

        AtomicInteger countedTrees = new AtomicInteger();

        coordinatesMap.forEach((x, yList) -> {
            List<int[]> achievableTrees = new ArrayList<>();

            for (Integer integer : yList) {
                achievableTrees.add(new int[]{x, integer});
            }
            coordinatesMap.forEach((x2, yList2) -> {
                if(x2 > x) {
                    for (int y2 : yList2) {
                        if (!yList.isEmpty()) {
                            if (y2 > yList.getFirst()) {
                                achievableTrees.add(new int[]{x2, y2});
                            }
                        }
                    }
                }
            });

            achievableTreesFromXPoint.put(x, achievableTrees);
        });

        achievableTreesFromXPoint.forEach((x, yList) -> {

            for(int i = 0 ; i < coordinatesMap.get(x).size(); i++) {
                int achievableX = yList.get(i)[0];
                int achievableY = yList.get(i)[1];

                for(int j = i+1 ; j < yList.size(); j++) {
                    int nextAchievableX = yList.get(j)[0];
                    int nextAchievableY = yList.get(j)[1];

                    int bottomBoundary = list.size()-1;
                    int leftBoundary = 0;

                    int a, b;
                    if(nextAchievableX >= achievableX && nextAchievableY > achievableY) {
                        a = nextAchievableY - achievableY;
                        b = nextAchievableX - achievableX;
                    } else continue;

                    int possibleP1Y = achievableY - b;
                    int possibleP1X = achievableX + a;
                    int possibleP2Y = nextAchievableY - b;
                    int possibleP2X = nextAchievableX + a;

                    if(possibleP1Y >= leftBoundary && possibleP2X <= bottomBoundary && possibleP2Y >= leftBoundary && possibleP1X <= bottomBoundary) {
                        if(list.get(possibleP1X).get(possibleP1Y) == '#') {
                            if(list.get(possibleP2X).get(possibleP2Y) == '#') {
                                countedTrees.getAndIncrement();
                            }
                        }
                    }
                }
            }
        });

        System.out.println(countedTrees.get());
    }
}
