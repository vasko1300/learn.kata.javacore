package ru.vasko1300.CoreModules;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class K5_2_15_System {
    static void main() {
        List<Integer> rawInts = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextInt()) {
            rawInts.add(scanner.nextInt());
        }
//        scanner.nextLine();
        int i;
        for (i = rawInts.size() - 1; i >= 0; i--) {
            if (i % 2 != 0) {
                System.out.print(rawInts.get(i));
                if (i != 0) System.out.print(" ");
            }
        }
    }
}
