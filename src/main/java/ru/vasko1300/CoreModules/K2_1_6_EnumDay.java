package ru.vasko1300.CoreModules;

public class K2_1_6_EnumDay {
    public static void main(String[] args) {
        System.out.println(Day.SUNDAY.getRusName());
        System.out.println(Day.SUNDAY.isWeekend());
    }

    public enum Day {
        MONDAY("Понедельник"),
        TUESDAY("Вторник"),
        WEDNESDAY("Среда"),
        THURSDAY("Четверг"),
        FRIDAY("Пятница"),
        SATURDAY("Суббота"),
        SUNDAY("Воскресенье");

        private String rusName;

        Day(String rusName) {
            this.rusName = rusName;
        }

        public boolean isWeekend() {
            return this == SATURDAY || this == SUNDAY;
        }

        public String getRusName() {
            return rusName;
        }
    }
}
