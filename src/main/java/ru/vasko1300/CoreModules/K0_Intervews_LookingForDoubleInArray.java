package ru.vasko1300.CoreModules;

import java.util.HashMap;

public class K0_Intervews_LookingForDoubleInArray {
    public static void main(String[] args) {
        int[] arr = {-5, 0, 4, -10, 21, 6, 4, 1, 7, 11, 4, -22};
        lookingDouble1(arr);
        lookingDouble2(arr);
    }
    public static void lookingDouble1(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int doubleCount = 1;
        int repeatingNumber = 0;
        for (int i = 0; i < arr.length; i++) {
            if (!map.containsKey(arr[i])) {
                map.put(arr[i], 0);
            } else {
                repeatingNumber = arr[i];
                doubleCount++;
            }
        }
        System.out.println("Число " + repeatingNumber + " повторяется " + doubleCount + " раз");
    }

    public static void lookingDouble2(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int element : arr) {
            map.put(element, map.getOrDefault(element, 0) + 1);
        }
        for (var set : map.entrySet()) {
            if (set.getValue() > 1) {
                System.out.println("Число " + set.getKey() + " повторяется " + set.getValue() + " раз");
            }
        }
    }
}
