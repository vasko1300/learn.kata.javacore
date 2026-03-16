package ru.vasko1300.CoreModules;

import java.math.BigDecimal;

public class K1_2_9_doubleExpression {
    public static void main(String[] args) {
        double a = 0.1;
        double b = 0.7;
        double c = 0.8;
        System.out.println(doubleExpression1(a, b, c));
        System.out.println(doubleExpression2(a, b, c));
    }

//    Сравнение с учетом допустимой погрешности
    public static boolean doubleExpression1(double a, double b, double c) {
        double d = a + b;
        double epsilon = 1E-4; // Погрешность 0.0001
        return Math.abs(d - c) < epsilon;
    }

//    Сравнение без погрешности. Переменной BigDecimal необходимо присваивать не просто значение double,
//    а строковое (визуальное) представление переменной double, т.к. сама переменная double хранится в
//    неточном формате (не 0.1, а 0.100000000000000000007658...)
    public static boolean doubleExpression2(double a, double b, double c) {
        BigDecimal aB = new BigDecimal(String.valueOf(a));
        BigDecimal bB = new BigDecimal(String.valueOf(b));
        BigDecimal cB = new BigDecimal(String.valueOf(c));
        BigDecimal dB = aB.add(bB);
        return dB.equals(cB);
    }
}
