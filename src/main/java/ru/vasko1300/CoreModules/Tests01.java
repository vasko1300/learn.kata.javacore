package ru.vasko1300.CoreModules;

import java.util.Scanner;

public class Tests01 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);    // Локальная переменная, поэтому либо передаем ее методу,
        // либо делаем ее статической

        inputOperationNumber(in);
        inputOperationNumberPlus(in);
        compareTwoIntFromScanner(in);
        twoConditionsForIntFromScanner(in);
        bankDeposit(in);

        in.close(); // В случае с System.in в короткоживущих программах является не обязательным, но лучшей практикой
        // System.in живет вне методов, поэтому если его закрыть после одного из методов, то он полностью
        // и навсегда закроет его. Именно поэтому лучше закрывать его в конце программы
    }

    public static void compareTwoIntFromScanner(Scanner in) {
        System.out.println("Введи 2 числа через пробел:");
        int a = in.nextInt();
        int b = in.nextInt();
        if (a > b) {
            System.out.println(a + " больше чем " + b);
        } else if (a < b) {
            System.out.println(a + " меньше чем " + b);
        } else {
            System.out.println(a + " равно " + b);
        }
        in.nextLine(); // Очищает оставшиеся в строке токены, чтобы они вдруг не попали в другой метод
    }

    public static void twoConditionsForIntFromScanner(Scanner in) {
        System.out.println("Введи число:");
        int a = in.nextInt();
        String str = (a < 9 && a > 2) ? "Число больше 2 и меньше 9" : "Неизвестное число";
        System.out.println(str);
        in.nextLine();
    }

    public static void bankDeposit(Scanner in) {
        System.out.println("Введите сумму депозита:");
        float depoAmmount = in.nextInt();
        in.nextLine();
        if (depoAmmount < 100) depoAmmount += depoAmmount * 0.05;
        if (depoAmmount >= 100 && depoAmmount < 200) depoAmmount += depoAmmount * 0.07;
        if (depoAmmount >= 200) depoAmmount += depoAmmount * 0.1;
        System.out.println("Сумма с процентами составит: " + depoAmmount);
    }

    public static void inputOperationNumber(Scanner in) {
        System.out.println("Введите номер операции: \n1.Сложение  \n2.Вычитание  \n3.Умножение");
        int choice = in.nextInt();
        String str = switch (choice) {
            case 1 -> "Сложение";
            case 2 -> "Вычитание";
            case 3 -> "Умножение";
            default -> "Ты дебил?";
        };
        System.out.println(str);
    }

    public static void inputOperationNumberPlus(Scanner in) {
        System.out.println("Введите номер операции, пробел и два числа через пробел, с которыми хотите произвести " +
                "операцию: \n1.Сложение  \n2.Вычитание  \n3.Умножение");
        int operation = in.nextInt();
        int var1 = in.nextInt();
        int var2 = in.nextInt();
        String str = switch (operation) {
            case 1 -> "Результат операции: " + (var1 + var2);
            case 2 -> "Результат операции: " + (var1 - var2);
            case 3 -> "Результат операции: " + (var1 * var2);
            default -> "Ты дебил?";
        };
        System.out.println(str);
    }
}