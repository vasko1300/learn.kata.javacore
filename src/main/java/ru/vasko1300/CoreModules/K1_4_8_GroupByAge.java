package ru.vasko1300.CoreModules;

public class K1_4_8_GroupByAge {
    public static void main(String[] args) {
        int age = 1;
        K1_4_8_GroupByAge candicateA = new K1_4_8_GroupByAge();
        System.out.println(candicateA.determineGroup(age));
        System.out.println(determineGroup2(age));
    }

    public int determineGroup(int age) {
        if (age >= 7 && age <= 13) {
            return 1;
        } else if (age >= 14 && age <= 17) {
            return 2;
        } else if (age >= 18 && age <= 65) {
            return 3;
        }
        return -1;
    }

    public static int determineGroup2(int age) {
        return (age >= 7 && age <= 13) ? 1 : (age >= 14 && age <= 17) ? 2 : (age >= 18 && age <= 65) ? 3 : -1;
    }
}
