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
        //part2(list, coordinatesMap);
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
//        Map<Integer, List<int[]>> achievableTreesFromXPoint = new HashMap<>();
//
//        AtomicInteger countedTrees = new AtomicInteger();
//
//        coordinatesMap.forEach((x, yList) -> {
//            List<int[]> achievableTrees = new ArrayList<>();
//
//            for(int i = 0 ; i < yList.size(); i++) {
//                achievableTrees.add(new int[] {x, yList.get(i)});
//            }
//
//            for(int i = 0 ; i < yList.size(); i++) {
//                int y = yList.get(i);
//
//                coordinatesMap.forEach((x2, yList2) -> {
//                    if(x2 > x) {
//                        for(int j = 0 ; j < yList2.size(); j++) {
//                            int y2 = yList2.get(j);
//
//                            if(y2 > y) {
//                                achievableTrees.add(new int[] {x2, y2});
//                            }
//                        }
//                    }
//                });
//            }
//
//            achievableTreesFromXPoint.put(x, achievableTrees);
//        });
//
//        achievableTreesFromXPoint.forEach((x, yList) -> {
//
//            for(int i = 0 ; i < yList.size(); i++) {
//                int achievableX = yList.get(i)[0];
//                int achievableY = yList.get(i)[1];
//
//                for(int j = i+1 ; j < yList.size(); j++) {
//                    int nextAchievableX = yList.get(j)[0];
//                    int nextAchievableY = yList.get(j)[1];
//
//                    int boundary = list.size()-1;
//
//                    int a = nextAchievableY - achievableY;
//                    int b = nextAchievableX - achievableX;
//
//                    int offset1X = achievableX+a;
//                    int offset1Y = achievableY-b;
//                    int offset2X = nextAchievableX+a;
//                    int offset2Y = nextAchievableY-b;
//
//                    System.out.println(offset1X + " " + offset1Y + " " + offset2X + " " + offset2Y);
//                    if(offset1X > 0 && offset1Y > 0 && offset2X < boundary && offset2Y < boundary) {
//                        if(list.get(offset1X).get(offset1Y) == '#') {
//                            if(list.get(offset2X).get(offset2Y) == '#') {
//                                countedTrees.getAndIncrement();
//                            }
//                        }
//                    }
//                }
//            }
//        });

        //System.out.println(countedTrees.get());
    }
}
