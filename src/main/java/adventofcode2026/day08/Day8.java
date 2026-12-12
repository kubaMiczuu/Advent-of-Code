package adventofcode2026.day08;

import common.InputReader;

import java.io.File;
import java.util.List;

public class Day8 {
    public static void main(String[] args) {
        File fileInput = new File("src/main/resources/adventofcode2026/day08/puzzle.txt");
        List<String> list = InputReader.readLines(fileInput);

        String seed = list.getFirst().split(": ")[1];
        long passwordStart = Long.parseLong(list.get(1).split(": ")[1]);
        int passwordLength = Integer.parseInt(list.get(2).split(": ")[1]);
        long passwordEnd = passwordStart + passwordLength;

        part1(seed, passwordStart, passwordEnd);
        part2(seed, passwordStart + 100000000000000L, passwordEnd + 100000000000000L);
    }

    private static void part1(String seed, long passwordStart, long passwordEnd) {
        StringBuilder passwordExtension = new StringBuilder(seed);

        int N = 1;
        while (passwordExtension.length() < passwordEnd) {
            String extension = passwordExtension.substring(N-1, N+N-1);

            for(int i = extension.length() - 1; i >= 0; i--) {
                passwordExtension.append(extension.charAt(i));
            }

            N++;
        }

        System.out.println(passwordExtension.substring((int) (passwordStart - 1), (int) (passwordEnd - 1)));
    }

    private static void part2(String seed, long passwordStart, long passwordEnd) {
        StringBuilder result = new StringBuilder();

        for(long pos = passwordStart; pos < passwordEnd; pos++) {
            result.append(findCharAt(seed, pos));
        }
        System.out.println(result);
    }

    private static char findCharAt(String seed, long pos) {
        while(pos > seed.length()) {
            long N = 1;
            long startIndex;
            long endIndex = seed.length();

            while(true) {
                startIndex = endIndex + 1;
                endIndex = startIndex + N - 1;

                if(endIndex >= pos) {
                    break;
                } else {
                    N++;
                }
            }

            long offset = pos - startIndex;
            pos = (2 * N - 1) - offset;
        }

        return seed.charAt((int) (pos - 1));
    }
}
