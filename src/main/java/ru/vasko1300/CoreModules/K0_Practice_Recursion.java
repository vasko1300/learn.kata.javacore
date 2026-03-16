package ru.vasko1300.CoreModules;

public class K0_Practice_Recursion {
    public static void main(String[] args) {
        int a = 5;
        int n = 3;
//        System.out.println(powerOfN(a, n));
//        countDown(a);
        int number = 478853932;
        numberToDigitsString(number);
    }
    public static int powerOfN(int a, int n) {
        if (n == 0) {
            return 1;
        }
        return a * powerOfN(a, --n);
    }
    public static void countDown(int a) {
        if (a == 0) {
            System.out.println(a);
            return;
        }
        System.out.println(a);
        countDown(--a);
    }
    public static void numberToDigitsString(int number) {
        number = Math.abs(number);
        if (number < 10) {
            System.out.print(number + " ");
            return;
        }

        numberToDigitsString(number / 10);
        System.out.print(number % 10 + " ");
    }
}
