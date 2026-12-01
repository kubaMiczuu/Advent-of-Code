package common;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LoadInputs {
    public static List<Long> getLongsList(Scanner inputFile) {
        List<Long> list = new ArrayList<>();
        while (inputFile.hasNextLine()) {
            long value = Long.parseLong(inputFile.nextLine());
            list.add(value);
        }
        inputFile.close();
        return list;
    }
}
