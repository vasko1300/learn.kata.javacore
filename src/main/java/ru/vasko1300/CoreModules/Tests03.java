package ru.vasko1300.CoreModules;

import java.util.Arrays;

public class Tests03 {
    public static void main(String[] args) {
        average(1, 2, 3, 4, 5);
        longestWord("one", "two", "three", "four");
        System.out.println(bool("XOR", true, true, false, true)); // AND, OR, XOR
    }

    public static void average(int... numbers) {
        System.out.println(Arrays.stream(numbers).average().orElse(0.0));
        ;
    }

    public static void longestWord(String... words) {
        String lw = "";
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > lw.length())
                lw = words[i];
        }
        System.out.println(lw);
    }

    public static boolean bool(String operator, boolean... bools) {
        switch (operator) {
            case "AND":
                for (int i = 1; i < bools.length; i++) {
                    if (bools[0] != bools[i]) {
                        return false;
                    }
                }
                return true;
            case "OR":
                for (int i = 0; i < bools.length; i++) {
                    if (bools[i] == true) {
                        return true;
                    }
                }
                return false;
            case "XOR":
                boolean result = bools[0];
                for (int i = 0; i < bools.length - 1; i++) {
                    result = result ^ bools[i + 1];
                    System.out.println(result + "1");
                }
                return result;
            default:
                throw new IllegalArgumentException("Неизвестный логический оператор");
        }
    }
}
