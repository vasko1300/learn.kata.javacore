package ru.vasko1300.CoreModules;

public class K1_4_10_isWeekendIfElse {
    public static void main(String[] args) {
        String weekday = "Saturday";
        System.out.println(isWeekend(weekday));
    }
    public static boolean isWeekend(String weekday) {
        if (weekday == "Saturday" || weekday == "Sunday") {
            return true;
        }
        return false;
    }
}
