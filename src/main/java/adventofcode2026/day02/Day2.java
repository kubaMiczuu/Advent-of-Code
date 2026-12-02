package adventofcode2026.day02;

import common.InputReader;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Day2 {
    public static void main(String[] args) {
        File inputFile = new File("src/main/resources/adventofcode2026/day02/puzzle.txt");
        List<Character> list = InputReader.getCharactersList(inputFile);
        part1(list);
        part2(list);
    }

    private static void part1(List<Character> list) {
        List<Character> waypoints = List.of('r', 'o', 'y', 'g', 'b', 'v');
        char currentPositionCharacter= 'r';

        int distance = 0;
        for (Character nextCharacter : list) {
            if(nextCharacter == currentPositionCharacter) {
                distance += 6;
            } else {
                int indexOfCurrent = waypoints.indexOf(currentPositionCharacter);
                int indexOfNext =  waypoints.indexOf(nextCharacter);

                if(indexOfNext > indexOfCurrent) {
                    distance += indexOfNext - indexOfCurrent;
                } else {
                    distance += 6-(indexOfCurrent-indexOfNext);
                }
            }
            currentPositionCharacter = nextCharacter;
        }
        System.out.println(distance);
    }

    private static void part2(List<Character> list) {
        List<Character> rearrangedList = new ArrayList<>();
        List<Character> waypoints = List.of('r', 'v', 'b', 'g', 'y', 'o');


        for (char currentCharacter : waypoints) {
            for (Character nextCharacter : list) {
                if (nextCharacter == currentCharacter) rearrangedList.add(nextCharacter);
            }
        }

        int distance = 0;
        char currentPositionCharacter= 'r';
        for(Character nextCharacter : rearrangedList) {
            if(nextCharacter == currentPositionCharacter) {
                distance += 6;
            }
            else {
                int indexOfCurrent = waypoints.indexOf(currentPositionCharacter);
                int indexOfNext = waypoints.indexOf(nextCharacter);
                distance += 6-(indexOfNext-indexOfCurrent);
                currentPositionCharacter = nextCharacter;
            }
        }
        System.out.println(distance);
    }
}
