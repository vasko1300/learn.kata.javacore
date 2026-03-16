package ru.vasko1300.CoreModules;

import java.util.*;

public class K5_2_13_symmetricDifference {
    static void main() {
        Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(0, 1, 2));
        System.out.println(symmetricDifference(set1, set2).toString());
    }
    public static <T> Set<T> symmetricDifference(Set<? extends T> set1, Set<? extends T> set2) {
        Set<T> setA = new HashSet<>(), setB = new HashSet<>();
        setA.addAll(set1);
        setB.addAll(set2);
        setA.removeAll(set2);
        setB.removeAll(set1);
        setA.addAll(setB);
        return setA;
    }
}
