package adventofcode2026.day04;

import common.InputReader;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day4 {
    public static void main(String[] args) {
        File fileInput = new File("src/main/resources/adventofcode2026/day04/puzzle.txt");
        List<List<Character>> list = InputReader.get2DimCharacterList(fileInput);
        part1(list);
        part2(list);
    }

    private static void part1(List<List<Character>> list) {
        int totalCost = 0;
        for(int i = 0; i < list.size(); i++) {
            totalCost += countCost(list.get(i));
        }

        System.out.println(totalCost);
    }

    private static void part2(List<List<Character>> list) {
        List<Character> simplifiedList = new ArrayList<>();
        for(List<Character> charactersRow : list) {
            simplifiedList.addAll(charactersRow);
        }

        System.out.println(countCost(simplifiedList));
    }

    private static int countCost(List<Character> list) {
        int totalCost = 0;

        Map<Integer, Character> letterIndexes = new HashMap<>();
        int rowLength = list.size();

        for(int j = 0; j < list.size(); j++) {
            if(list.get(j) != '?') letterIndexes.put(j, list.get(j));
        }

        for(int j = 1; j <= rowLength; j++) {
            Map<Integer, Character> remaindersList = new HashMap<>();

            boolean isValid = true;
            for(Map.Entry<Integer, Character> entry: letterIndexes.entrySet()) {
                int index = entry.getKey();
                char letter = entry.getValue();

                int remainder = index % j;

                if(!remaindersList.containsKey(remainder)) {
                    remaindersList.put(remainder, letter);
                } else {
                    char remaindersLetter = remaindersList.get(remainder);
                    if(remaindersLetter != letter) {
                        isValid = false;
                        break;
                    }
                }
            }
            if(isValid) {
                totalCost += j;
                break;
            }
        }

        return totalCost;
    }
}
