package adventofcode2026.day05;

import common.InputReader;

import java.io.File;
import java.util.*;
import java.util.function.UnaryOperator;

public class Day5 {
    public static void main(String[] args) {
        File fileInput = new File("src/main/resources/adventofcode2026/day05/puzzle.txt");
        List<String> buttons = InputReader.getButtonsList(fileInput);
        List<UnaryOperator<String>> operations = buttons.stream().map(Day5::parseButton).toList();

        part1(operations);
        part2(operations);
    }

    private static void part1(List<UnaryOperator<String>> operations) {
        int sum = 0;

        Set<String> reachable = new HashSet<>();
        reachable.add("0");
        for(int i = 0; i < 3; i++) {
            Set<String> next = new HashSet<>();
            for(String current: reachable) {
                for(UnaryOperator<String> op: operations) {
                    next.add(op.apply(current));
                }
            }
            reachable.addAll(next);
        }

        for(String current: reachable) {
            sum+=Integer.parseInt(current);
        }

        System.out.println(sum);
    }

    private static void part2(List<UnaryOperator<String>> operations) {
        int sum = 0;

        Set<String> visited = new HashSet<>();
        visited.add("0");
        Queue<String> queue = new ArrayDeque<>();
        queue.add("0");

        while(!queue.isEmpty()) {
            String current = queue.poll();

            for(UnaryOperator<String> op: operations) {
                String num =  op.apply(current);
                if(num.length() <= 4 && visited.add(num)) {
                    queue.add(num);
                }
            }
        }

        for(String current: visited) {
            sum+=Integer.parseInt(current);
        }

        System.out.println(sum);
    }

    private static String octalRepresentation(String input) {
        if(input.equals("0")) return input;

        int decimalNumber = Integer.parseInt(input);
        StringBuilder octalNumber = new StringBuilder();

        while(decimalNumber > 0) {
            octalNumber.append(decimalNumber % 8);
            decimalNumber /= 8;
        }

        return octalNumber.reverse().toString();
    }

    private static String backspace(String input) {
        if(input.isEmpty() || input.length() == 1) return String.valueOf(0);
        return input.substring(0, input.length() - 1);
    }

    private static String AtoB(String input, String A, String B) {
        return input.replaceAll(A, B);
    }

    private static String appendA(String input, String A) {
        if(input.equals("0")) return A;
        return input + A;
    }

    private static String multiplyByA(String input, String A) {
        int decimalNumber = Integer.parseInt(input);
        int multiplier = Integer.parseInt(A);

        return String.valueOf(decimalNumber * multiplier);
    }

    private static String divideByA(String input, String A) {
        double decimalNumber = Double.parseDouble(input);
        double devisor = Double.parseDouble(A);
        int quotient = (int) Math.floor(decimalNumber / devisor);
        return String.valueOf(quotient);
    }

    private static UnaryOperator<String> parseButton(String button) {

        if(button.equals("bksp")) return Day5::backspace;
        else if(button.equals("oct")) return Day5::octalRepresentation;
        else if(button.startsWith("/")) return input -> divideByA(input, button.substring(1));
        else if(button.startsWith("*")) return input -> multiplyByA(input, button.substring(1));
        else if(button.contains("->")) {
            String[] parts = button.split("->");
            return input -> AtoB(input, parts[0], parts[1]);
        }
        else if(Character.isDigit(button.charAt(0))) return input -> appendA(input, button);
        else throw new IllegalArgumentException("Invalid button");
    }
}
