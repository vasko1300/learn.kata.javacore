package ru.vasko1300.CoreModules;

public class K1_4_9_SwitchIsWeekend {
    public static void main(String[] args) {
        String weekday = "Sunday";
        System.out.println(isWeekend(weekday));
    }

    public static boolean isWeekend(String weekday) {
        switch (weekday) {
            case "Saturday", "Sunday" : return true;
            default: return false;
        }
    }
}
