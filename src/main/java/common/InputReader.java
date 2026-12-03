package common;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InputReader {
    public static List<Long> getLongsList(File inputFile) {

        try(Scanner fileScanner = new Scanner(inputFile)) {
            List<Long> list = new ArrayList<>();
            while (fileScanner.hasNextLine()) {
                long value = Long.parseLong(fileScanner.nextLine());
                list.add(value);
            }
            return list;
        } catch (FileNotFoundException e) {
            throw new UncheckedIOException("File not found, "+ e.getMessage(),e);
        }
    }

    public static List<Character> getCharactersList(File inputFile) {
        try(Scanner fileScanner = new Scanner(inputFile)) {
            List<Character> list = new ArrayList<>();
            while (fileScanner.hasNextLine()) {
                String value = fileScanner.nextLine();
                for(char c : value.toCharArray()) {
                    list.add(c);
                }
            }
            return list;
        } catch (FileNotFoundException e) {
            throw new UncheckedIOException("File not found, "+ e.getMessage(),e);
        }
    }

    public static List<List<Character>> get2DimCharacterList(File inputFile) {
        try(Scanner fileScanner = new Scanner(inputFile)) {
            List<List<Character>> twoDimList = new ArrayList<>();
            while (fileScanner.hasNextLine()) {
                List<Character> oneDimList = new ArrayList<>();
                String value = fileScanner.nextLine();
                for(char c : value.toCharArray()) {
                    oneDimList.add(c);
                }
                twoDimList.add(oneDimList);
            }
            return twoDimList;
        } catch (FileNotFoundException e) {
            throw new UncheckedIOException("File not found, "+ e.getMessage(),e);
        }
    }
}
