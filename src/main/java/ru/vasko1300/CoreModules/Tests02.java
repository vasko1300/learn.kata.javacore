package ru.vasko1300.CoreModules;

import java.util.Arrays;
import java.util.Scanner;

public class Tests02 {
    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
//        populationCalculation1();
//        populationCalculation2();
//        multiplicationTable();
//        multiplicationInCycleFromScanner();
//        factorial();
        maxFromScanner();
        in.close();
    }

    public static void populationCalculation1() {
        double currentPopulation = 10_000_000.0;
        double futurePopulation;
        int birthRate = 14;
        int mortalityRate = 8;
        double annualGrowth = (double) (birthRate - mortalityRate) / 1000;
        int period = 10;
        futurePopulation = currentPopulation * Math.pow((1 + annualGrowth), period);
        System.out.printf("%,d", (int) futurePopulation);

        for (int year = 1; year <= period; year++) {
            currentPopulation += currentPopulation * annualGrowth;
            System.out.println((int) currentPopulation);
        }
    }

    public static void populationCalculation2() {
        int population = 10_000_000;
        int birth = 14;
        int death = 8;
        int period = 10;
        for (int year = 1; year <= 10; year++) {
            if (birth > 7 && year > 1) birth--;
            if (death > 6 && year > 1) death--;
            population += population * (birth - death) / 1000;
            System.out.printf("Население через %d лет: %d (рождаемость %d, смертность %d)\n", year, population, birth, death);
        }
    }

    public static void multiplicationTable() {
        for (int v = 1; v < 10; v++) {
            for (int h = 1; h <10; h++) {
                System.out.printf("%d\t", v * h);
            }
            System.out.println();
        }
    }

    public static void multiplicationInCycleFromScanner() {
        int choice = 0;
        do {
            System.out.println("Введи 2 числа (через пробел или Enter): ");
            int a = in.nextInt();
            int b = in.nextInt();
            in.nextLine();
            System.out.println(a * b + " Введи 1, если хочешь продолжить ");
            choice = in.nextInt();
        }
        while (choice == 1);
    }

    public static void factorial() {
        System.out.print("Введи факториал аргумента: ");
        int argument = in.nextInt();
        int factorial = 1;
        for (int i = 1; i <= argument; i++) {
            factorial *= i;
        }
        System.out.println(factorial);
        in.nextLine();
    }

    public static void maxFromScanner() {
        int n = 5;
        int token = 0;
        int maxToken = 0;
        System.out.println("Введи последовательность из " + n + " чисел: ");
        for (int i = 0; i < n; i++) {
            token = in.nextInt();
            if (token > maxToken) maxToken = token;
        }
        in.nextLine();
        System.out.println(maxToken);
    }
}