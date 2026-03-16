package ru.vasko1300.CoreModules;

import java.util.Scanner;

public class K4_3_7_SystemInSystemOut {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double sum = 0;

        while (scanner.hasNext()) {
            String token = scanner.next();
            try {
                double number = Double.parseDouble(token);
                sum += number;
            } catch (NumberFormatException e) {

            }
        }
        System.out.printf("%.6f", sum);
    }
}
