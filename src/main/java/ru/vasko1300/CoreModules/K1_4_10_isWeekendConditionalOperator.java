package ru.vasko1300.CoreModules;

public class K1_4_10_isWeekendConditionalOperator {
    public static void main(String[] args) {
        String weekday = "Sunday";
        System.out.println(checkWeekend(weekday));
    }
    public static String checkWeekend(String weekday) {
        return (weekday == "Saturday" || weekday == "Sunday") ? "Ура, выходной!" : "Надо еще поработать";
    }
}
