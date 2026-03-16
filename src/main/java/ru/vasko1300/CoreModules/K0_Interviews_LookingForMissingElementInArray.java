package ru.vasko1300.CoreModules;

import java.util.Arrays;

public class K0_Interviews_LookingForMissingElementInArray {
    public static void main(String[] args) {
        int n = 100; // Пример известного нам n
        int[] array = new int[n - 1]; // Создаем массив с количеством элементов на 1 меньше, т.к. одно число пропущено
        int i;
        int value = 1;
        for (i = 0; i < 37; i++, value++) { // Заполняем массив значениями от 1 до 37 (индексы от 0 до 36). 38 пропущено
            array[i] = value;
        }
        for (value = value + 1; i < array.length; i++, value++) { // Заполняем массив значениями от 39 до 100 (индексы 38-98)
            array[i] = value;
        }
        int arraySum = Arrays.stream(array).sum();
        int oneToNSum = n * (n + 1) / 2;    // Формула Гаусса
        System.out.println(oneToNSum - arraySum);
    }
}
