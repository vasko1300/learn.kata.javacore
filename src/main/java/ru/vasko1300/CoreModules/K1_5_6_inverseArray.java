package ru.vasko1300.CoreModules;

import java.util.Arrays;

public class K1_5_6_inverseArray {
    public static void main(String[] args) {
        int[] direct = {1, 2, 4, 5, 7};
        System.out.println(Arrays.toString(inverseArray(direct)));
    }
    public static int[] inverseArray(int[] direct) {
        int[] indirect = new int[direct.length];
        for (int i = 0, j = direct.length - 1; i < indirect.length; i++, j--) {
            indirect[i] = direct[j];
        }
        return indirect;
    }
}
