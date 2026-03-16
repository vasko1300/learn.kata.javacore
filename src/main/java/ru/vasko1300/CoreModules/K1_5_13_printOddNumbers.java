package ru.vasko1300.CoreModules;

public class K1_5_13_printOddNumbers {
    public static void main(String[] args) {
        int[] array = {3,5,20,8,7,3,100};
        printOddNumbers0(array);
        printOddNumbers(array);
    }

    public static void printOddNumbers0(int[] arr) {
        if (arr.length != 0) {
            boolean firstOddDetected = false;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] % 2 != 0 && !firstOddDetected) {
                    System.out.print(arr[i]);
                    firstOddDetected = true;
                } else if (arr[i] % 2 != 0 && firstOddDetected) {
                    System.out.print("," + arr[i]);
                }
            }
            System.out.println();
        }
    }

    public static void printOddNumbers(int[] arr) {
        if (arr.length != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] % 2 != 0) {
                    sb.append(arr[i] + ",");
                }
            }
            if (!sb.isEmpty()) {
                sb.setLength(sb.length() - 1);
                System.out.println(sb);
            }
        }
    }
}
