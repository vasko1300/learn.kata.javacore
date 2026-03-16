package ru.vasko1300.CoreModules;

public class K0_Intervews_DiapasonsInArray {
    public static void main(String[] args) {
        int[] arr = {2, 4, 5, 9, 15, 16, 17, 18, 19, 101};
        System.out.println(toStringWithRanges(arr));
    }
    public static String toStringWithRanges(int[] arr) {
        String output = String.valueOf(arr[0]);
        boolean interval = false;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] - arr[i - 1] == 1) {     // Если есть последовательность
                if (!interval) {                // А ранее ее не было (т.е. она сейчас началась)
                    output += "-";              // То добавляем дефис
                    interval = true;            // Переключаем флаг на текущую последовательность
                }
            } else {
                if (interval){                  // Если нет последовательности, но до этого была
                    // + крайний элемент последовательности + запятая + текущий элемент
                    output += arr[i - 1] + ", " + arr[i];
                    interval = false;           // Переключаем флаг на отсутствие последовательности (окончена)
                } else {                        // Если нет последовательности и до этого ее тоже не было
                    output += ", " + arr[i];    // + запятая + текущий элемент
                }
            }
        }
        return output;
    }
}
