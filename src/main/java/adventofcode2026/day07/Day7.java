package adventofcode2026.day07;

import common.InputReader;

import java.io.File;
import java.util.*;

public class Day7 {
    public static void main(String[] args) {
        File fileInput = new File("src/main/resources/adventofcode2026/day07/puzzle.txt");
        List<String> list = InputReader.readLines(fileInput);

        Map<String, Point> known = new HashMap<>();
        List<OffsetRule> offsetRules = new ArrayList<>();
        List<BetweenRule> betweenRules = new ArrayList<>();

        for(String line : list) {
            if(line.contains(" is at ")) {
                String[] parts =  line.split(" is at ");
                String[] coords = parts[1].split(",");
                known.put(parts[0], new Point(Integer.parseInt(coords[0]), Integer.parseInt(coords[1])));
            } else if(line.contains(" is between ")) {
                String[] parts =  line.split(" is between ");
                String[] neighbours = parts[1].split(" and ");
                betweenRules.add(new BetweenRule(parts[0], neighbours[0],  neighbours[1]));
            } else {
                String[] parts = line.split(" is ");
                String[] about = parts[1].split(" from ");
                String[] coords = about[0].split(",");
                offsetRules.add(new OffsetRule(parts[0], about[1], new Point(Integer.parseInt(coords[0]), Integer.parseInt(coords[1]))));
            }
        }

        part1(known, offsetRules, betweenRules);
    }

    public static void part1(Map<String, Point> known, List<OffsetRule> offsetRules, List<BetweenRule> betweenRules) {

        boolean anythingAdded = true;
        while(anythingAdded) {
            anythingAdded = false;

            for(OffsetRule offsetRule : offsetRules) {
                if(known.containsKey(offsetRule.base) && !known.containsKey(offsetRule.target)) {
                    int basePointX = known.get(offsetRule.base).x;
                    int basePointY = known.get(offsetRule.base).y;
                    int targetPointX = basePointX + offsetRule.point.x;
                    int targetPointY = basePointY + offsetRule.point.y;
                    known.put(offsetRule.target, new Point(targetPointX, targetPointY));
                    anythingAdded = true;
                } else if(!known.containsKey(offsetRule.base) && known.containsKey(offsetRule.target)) {
                    int targetPointX = known.get(offsetRule.target).x;
                    int targetPointY = known.get(offsetRule.target).y;
                    int basePointX = targetPointX - offsetRule.point.x;
                    int basePointY =  targetPointY - offsetRule.point.y;
                    known.put(offsetRule.base, new Point(basePointX, basePointY));
                    anythingAdded = true;
                }
            }

            for(BetweenRule betweenRule : betweenRules) {
                if(known.containsKey(betweenRule.a) && known.containsKey(betweenRule.b) && !known.containsKey(betweenRule.mid)) {
                    int x = (known.get(betweenRule.a).x+known.get(betweenRule.b).x)/2;
                    int y = (known.get(betweenRule.a).y+known.get(betweenRule.b).y)/2;
                    known.put(betweenRule.mid,  new Point(x, y));
                    anythingAdded = true;
                } else if(known.containsKey(betweenRule.a) && !known.containsKey(betweenRule.b) && known.containsKey(betweenRule.mid)) {
                    int x = known.get(betweenRule.mid).x * 2 - known.get(betweenRule.a).x;
                    int y = known.get(betweenRule.mid).y * 2 - known.get(betweenRule.a).y;
                    known.put(betweenRule.b,  new Point(x, y));
                    anythingAdded = true;
                } else if(!known.containsKey(betweenRule.a) && known.containsKey(betweenRule.b) && known.containsKey(betweenRule.mid)) {
                    int x = known.get(betweenRule.mid).x * 2 - known.get(betweenRule.b).x;
                    int y = known.get(betweenRule.mid).y * 2 - known.get(betweenRule.b).y;
                    known.put(betweenRule.a,  new Point(x, y));
                    anythingAdded = true;
                }
            }
        }

        System.out.println(known.get("SHOVEL"));

        part2(known, offsetRules, betweenRules);
    }

    public static void part2(Map<String, Point> known, List<OffsetRule> offsetRules, List<BetweenRule> betweenRules) {
        Map<String, Integer> columns = new HashMap<>();
        for(OffsetRule offsetRule : offsetRules) {
            columns.putIfAbsent(offsetRule.base, columns.size());
            columns.putIfAbsent(offsetRule.target, columns.size());
        }
        for(BetweenRule betweenRule : betweenRules) {
            columns.putIfAbsent(betweenRule.a, columns.size());
            columns.putIfAbsent(betweenRule.b, columns.size());
            columns.putIfAbsent(betweenRule.mid, columns.size());
        }
        for(String name : known.keySet()) {
            columns.putIfAbsent(name, columns.size());
        }

        int numVar = columns.size();
        int numEq = known.size()+offsetRules.size()+betweenRules.size();

        double[][] matrix =  new double[numEq][numVar + 2];
        int row = 0;

        for(Map.Entry<String, Point> entry : known.entrySet()) {
            matrix[row][columns.get(entry.getKey())] = 1;
            matrix[row][numVar] = entry.getValue().x;
            matrix[row][numVar + 1] = entry.getValue().y;
            row++;
        }
        for(OffsetRule offsetRule : offsetRules) {
            matrix[row][columns.get(offsetRule.base)] -= 1;
            matrix[row][columns.get(offsetRule.target)] += 1;
            matrix[row][numVar] = offsetRule.point.x;
            matrix[row][numVar + 1] = offsetRule.point.y;
            row++;
        }
        for(BetweenRule betweenRule : betweenRules) {
            matrix[row][columns.get(betweenRule.mid)] += 2;
            matrix[row][columns.get(betweenRule.a)] -= 1;
            matrix[row][columns.get(betweenRule.b)] -= 1;
            row++;
        }

        int pivotRow = 0;
        for(int col = 0; col < numVar && pivotRow < numEq; col++) {

            int bestRow = pivotRow;
            for(int r = pivotRow; r < numEq; r++) {
                if(Math.abs(matrix[r][col]) > Math.abs(matrix[bestRow][col])) {
                    bestRow = r;
                }
            }
            if(Math.abs(matrix[bestRow][col]) <= 1e-9) continue;

            double[] temp = matrix[pivotRow];
            matrix[pivotRow] = matrix[bestRow];
            matrix[bestRow] = temp;

            double pivotVal =  matrix[pivotRow][col];
            for(int c = col; c < numVar + 2; c++) {
                matrix[pivotRow][c] /= pivotVal;
            }

            for(int r = 0; r < numEq; r++) {
                if(r == pivotRow) continue;

                double factor = matrix[r][col];
                if(Math.abs(factor) <= 1e-9) continue;

                for(int c = col; c < numVar + 2; c++) {
                    matrix[r][c] -= factor *  matrix[pivotRow][c];
                }

            }

            pivotRow++;
        }

        int colX = columns.get("X");
        for(int r = 0; r < numEq; r++) {
            if(Math.abs(matrix[r][colX] - 1.0) < 1e-6) {
                System.out.println(Math.round(matrix[r][numVar]));
                System.out.println(Math.round(matrix[r][numVar + 1]));
            }
        }

    }

    public record Point(int x, int y) {}

    public record OffsetRule(String target, String base, Point point) {}

    public record BetweenRule(String mid, String a, String b) {}
}

