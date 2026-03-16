package ru.vasko1300.CoreModules;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;

/**
 * Live Templates for Editor
 * m     main method declaration
 * sout  println statement
 * souf  printf statement
 */

public class K0_Notes_Variables {
    public static void main(String[] args) {
//        АРИФМЕТИКА С BYTE И SHORT
//        В арифметических выражениях с переменными типа byte, short, char вычисления выполняются как с типом
//        int, т.е. с помощью 32-битной арифметики, а полученный результат будет 32-битным (т.е. int).
//        Поэтому, если хотим получить/сохранить результат в byte, то нужно конвертировать результат:
        byte a = 3;
        byte b = 4;
//        Приведение к примитивному типу byte:
        byte c = (byte) (a + b); // Это называется ПРИВЕДЕНИЕ ТИПА
//        Приведение к экземплярному типу Byte:
        byte x = Byte.parseByte(String.valueOf(a + b), 10); //radix 10 является дефолтным
//        Приведение для double через DecimalFormat:
        // Через DecimalFormat
        String s = "135.13";
        try {
            boolean ld = false;
            {
                // Создаем DecimalFormat без указания локализации
                DecimalFormat decimalFormat = new DecimalFormat("#.##");

                // Получаем символы для текущей локализации
                DecimalFormatSymbols symbols = decimalFormat.getDecimalFormatSymbols();

                // Выводим текущий десятичный разделитель
                String localeDecimal = String.valueOf(symbols.getDecimalSeparator());
                ld = (localeDecimal.equals(","));
            }
            DecimalFormat decimalFormat;
            Locale locale;
            DecimalFormatSymbols symbols;
            if (ld) {
                locale = Locale.US;
                symbols = new DecimalFormatSymbols(locale);
                decimalFormat = new DecimalFormat("#.##", symbols);
            } else {
                decimalFormat = new DecimalFormat("#.##");
            }
            double d = decimalFormat.parse(s).doubleValue();
            System.out.println("Double value for 135.130 is " + d);
        } catch (ParseException e) {
            e.printStackTrace();
        }
//        Деление целочисленных значений происходит с отбрасыванием остатка. Чтобы узнать остаток от
//        деления, необходимо воспользоваться оператором % (оператор деления по модулю)
        {
            System.out.println("Остаток от деления 6/3: " + 6 % 3); // 0
            System.out.println("Остаток от деления 7/3: " + 7 % 3); // 1
            System.out.println("Остаток от деления 8/3: " + 8 % 3); // 2
            System.out.println("Остаток от деления 9/3: " + 9 % 3); // 0
        }
//        Для проведения арифметических действий повышенной точности (финансовые расчеты) есть
//        специальный класс BigInteger

//        Для удобства разделения разрядов можно использовать знак подчеркивания
        int razryad = 1_000_000;
//        Конвертация строки в int (или любой другой численный тип)
        String myString = "127";
        int myInt = Integer.parseInt(myString);
        byte myByte = Byte.parseByte(myString);
        System.out.println("Int: " + myInt + " Byte: " + myByte);
//        Конвертация int в строку
        int number = 1;
        String str1 = "" + number;               // плохая практика
        String str2 = String.valueOf(number);    // хорошая практика
        double double1 = 0.0000476658;
        System.out.println(String.valueOf(double1));; // Особенность округления такого числа - оно будет
        // записано в строку научном формате. Чтобы этого не происходило можно воспользоваться format
        System.out.println(String.format("%.12f", double1));
        System.out.println(Double.toString(double1));
        System.out.println(double1 + "");

//        Дополнительные манипуляции между int и String
        int number2 = 777;
        String str4 = String.format("%06d", number2);   // добавляет нули чтобы число стало 6-значным
        System.out.println(str4);
//        Дополнительные обозначения для long и float (иначе будут считаться как int/double соотв-но)
//        Для проведения арифметических действий повышенной точности (финансовые расчеты) есть
//        специальный класс BigDecimal
        long myLong = 1001L;
        float ruble = 10.5F;
//        Перевод числовых строк между разными системами счисления
        System.out.println(Integer.parseInt("1000", 2)); // Из 2й в 10ю
//        Особенность деления double на ноль - результат равен infinity
//        Если из infinity вычесть infinity, получится NaN
        double positive_infinity = 12.0 / 0;
        System.out.println(positive_infinity);
        System.out.println(positive_infinity - positive_infinity);

        System.out.println(Locale.getDefault());

//        CHAR представляющее собой символ UTF-16 (буквы и цифры), В Java для char используется
//        кодировка Unicode и для хранения Unicode-символов используется 16 бит.
//        Диапазон допустимых значений - от 0 до 65536 (отрицательных значений не существует).
//        Инициализировать можно как кодом символа, так и самим символом в одинарных кавычках
        char ch1, ch2, ch3;
        ch1 = 67;
        ch2 = 'a';
        ch3 = '\u0054'; // Любые символы также можно записать в 16-ричном представлении escape-последовательности
        String chStr = "";
        chStr = "" + ch1+ ch2 + ch3;
        System.out.println(chStr);
//        CHAR можно использовать в арифметических операциях. Например, ch = x, ch++, ch = y
//        при этом результат будет в int
        int int1 = ch1 + 1;
        System.out.println(int1);
//        Отображение CHAR по переменной int
        int ascii = 65;
        char ch4 = (char)ascii;
        System.out.println(ch4);
//        Character является оболочкой для char (также как Integer для int)
//        У класса Character огромное кол-во констант и методов

//        Вычисления float и double производятся с использованием сопроцессора (FPU), а он может
//        быть 80 битным, поэтому на разных ПК результат вычислений может отличаться. Чтобы этого не
//        происходило, необходимо в декларации метода указать ключевое слово strictfp

//        Для преобразования boolean в int можно использовать тернарный оператор. Его синтаксис:
//        int a = условие ? значение если истина : значение если ложь. Пример: int a = bool ? 1 : 0

//        ПРЕОБРАЗОВАНИЯ в СТРОКУ
        {
            int i2 = 700;
            Integer i3 = 800;
            str1 = Integer.toString(i2); // Риск NullPointerException, если вместо int будет передан Integer
            str2 = Integer.toString(i2, 8); // Перевод int в 8-ричную систему счисления и перевод в строку
            String str3 = i3.toString(); // Может возвращать NullPointerException, т.к. i3 - объект (м.б. Null)
            str4 = String.valueOf(i2);
            System.out.println(str1 + "\n" + str2 + "\n" + str3 + "\n" + str4);

            Date date = new Date();
            str1 = String.format("Сегодня %tD и у меня есть %d рублей", date, i2);
            str2 = String.format("Вставка строки-переменной в эту строку: %s (строка равна 800)", str3);
            str3 = String.format("%f рублей = %.2f", i3.floatValue(), i3.floatValue());
            str4 = String.format("%-10d | %10d", i2, i2);
            System.out.println(str1 + "\n" + str2 + "\n" + str3 + "\n" + str4);

            DecimalFormat numberFormat = new DecimalFormat("##,#0.000"); // % умножает на 100 и добавляет %
            str1 = numberFormat.format(12345);
            System.out.println(str1);

            StringBuilder sB = new StringBuilder(); // Есть еще потокобезопасный, но более медленный StringBuffer
            sB.append(i2);
            sB.append(i3);
            str1 = sB.toString();
            System.out.println(str1);
        }
    }
}