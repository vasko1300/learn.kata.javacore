package ru.vasko1300.BasicModules;

public class K1_7_2_IncrementIfPositive {
    public static void main(String[] args){
        int a = 8;
        int b = 0;
        int c = -10;
        System.out.println(incrementIfPositive(a));
        System.out.println(incrementIfPositive(b));
        System.out.println(incrementIfPositive(c));
    }
    public static int incrementIfPositive(int a){
        if (a > 0){
            return ++a;
        } else {
            return a;
        }
    }
}
