package adventofcode2026.day1;

import common.LoadInputs;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Day1 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner inputFile = new Scanner(new File("src/main/resources/adventofcode2026/day01/puzzle.txt"));
        List<Long> list = LoadInputs.getLongsList(inputFile);
        Map<Long, Long> map  = new HashMap<>();
        for (Long value : list) {
            map.put(value, map.getOrDefault(value, 0L) + 1);
        }

        List<Long> sortedValues = map.values().stream().sorted().toList();

        part1(sortedValues, map);
        part2(sortedValues, map);
    }

    private static void part1(List<Long> sortedValues, Map<Long, Long> map){
        int listSize = sortedValues.size()-1;

        List<Long> commonValues = new ArrayList<>();

        map.forEach((key, value) -> {
            if(value.equals(sortedValues.get(listSize)) || value.equals(sortedValues.get(listSize-1)) || value.equals(sortedValues.get(listSize-2))) {
                commonValues.add(key);
            }
        });

        System.out.println(commonValues.get(0)*commonValues.get(1)*commonValues.get(2));

    }

    private static void part2(List<Long> sortedValues, Map<Long, Long> map) {
        List<Long> commonValues = new ArrayList<>();

        map.forEach((key, value) -> {
            if(value.equals(sortedValues.get(0)) || value.equals(sortedValues.get(1)) || value.equals(sortedValues.get(2))) {
                commonValues.add(key);
            }
        });

        System.out.println(commonValues.get(0)*commonValues.get(1)*commonValues.get(2));

    }
}
