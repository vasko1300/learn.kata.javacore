package ru.vasko1300.BasicModules;
//читать из консоли введенные пользователем строки, числа, арифметические операции проводимые между ними и выводить в консоль результат их выполнения

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class K2_1_2_Calc {
    public static void main(String[] args) {
        Main myScan = new Main();
        System.out.println("Введите арифметическую операцию: ");
        System.out.println(myScan.calc(Main.scan()));
    }
}

class Main {
    boolean isRoman;

    public static String scan() {
        Scanner in = new Scanner(System.in);
        String sc = in.nextLine();
        return sc;
    }

    public String calc(String inputString) {
        String[] parsed = parseInput(inputString);
        String calculated = calc2(parsed);
        return calculated;
    }

    String[] parseInput(String input) {
        String regexArab = "^(\\d{1,2})\\s*([+\\-*/])\\s*(\\d{1,2})$";
        Pattern patternArab = Pattern.compile(regexArab);
        Matcher matcherArab = patternArab.matcher(input);
        if (matcherArab.find()) {
            String arg1 = matcherArab.group(1);
            String oprtr = matcherArab.group(2);
            String arg2 = matcherArab.group(3);
            return new String[]{arg1, oprtr, arg2};
        } else {
            String regexRome = "^(i|ii|iii|iv|v|vi|vii|viii|ix|x|I|II|III|IV|V|VI|VII|VIII|IX|X)\\s*([+\\-*/])\\s*(i|ii|iii|iv|v|vi|vii|viii|ix|x|I|II|III|IV|V|VI|VII|VIII|IX|X)$";
            Pattern patternRome = Pattern.compile(regexRome);
            Matcher matcherRome = patternRome.matcher(input);
            if (matcherRome.find()) {
                String arg1 = romanToArabic(matcherRome.group(1).toUpperCase());
                String oprtr = matcherRome.group(2);
                String arg2 = romanToArabic(matcherRome.group(3).toUpperCase());
                isRoman = true;
                return new String[]{arg1, oprtr, arg2};
            } else {
                throw new IllegalArgumentException("Неверный формат выражения");
            }
        }
    }

    String romanToArabic(String roman) {
        Map<Character, Integer> romanMap = new HashMap<>();
        romanMap.put('I', 1);
        romanMap.put('V', 5);
        romanMap.put('X', 10);
        romanMap.put('L', 50);
        romanMap.put('C', 100);
        romanMap.put('D', 500);
        romanMap.put('M', 1000);

        int total = 0;
        int prevValue = 0;
        for (int i = 0; i < roman.length(); i++) {
            char currentChar = roman.charAt(i);
            int currentValue = romanMap.get(currentChar);
            if (currentValue > prevValue) {
                total += currentValue - 2 * prevValue;
            } else {
                total += currentValue;
            }
            prevValue = currentValue;
        }
        return String.valueOf(total);
    }

    String calc2(String[] parsed) {
        int result = 0;
        String resultRome = "";
        if ((Integer.parseInt(parsed[0]) > 0) && (Integer.parseInt(parsed[0]) < 11) &&
                (Integer.parseInt(parsed[2]) > 0) && (Integer.parseInt(parsed[2]) < 11)) {
            switch (parsed[1]) {
                case "+" -> {
                    result = Integer.parseInt(parsed[0]) + Integer.parseInt(parsed[2]);
                    break;
                }
                case "-" -> {
                    result = Integer.parseInt(parsed[0]) - Integer.parseInt(parsed[2]);
                    break;
                }
                case "*" -> {
                    result = Integer.parseInt(parsed[0]) * Integer.parseInt(parsed[2]);
                    break;
                }
                case "/" -> {
                    result = Integer.parseInt(parsed[0]) / Integer.parseInt(parsed[2]);
                    break;
                }
            };
        } else {
            throw new IllegalArgumentException("Неверный формат выражения");
        }
        if (isRoman) {
            return arabicToRoman(result);
        } else {
            return String.valueOf(result);
        }
    }

    String arabicToRoman(int number) {
        int[] arabicValues = {100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] romanValues = {"C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < arabicValues.length; i++) {
            while (number >= arabicValues[i]) {
                result.append(romanValues[i]);
                number -= arabicValues[i];
            }
        }
        return result.toString();
    }
}