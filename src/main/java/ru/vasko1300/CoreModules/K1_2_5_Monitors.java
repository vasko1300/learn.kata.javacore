package ru.vasko1300.CoreModules;

public class K1_2_5_Monitors {
    public static void main(String[] args) {
        int monitors = 10;
        int programmers = 7;
        K1_2_5_Monitors zakupka = new K1_2_5_Monitors();
        System.out.println(zakupka.drawisMonitorsCounter(monitors, programmers));
    }
    public int drawisMonitorsCounter(int monitors, int programmers) {
        int noNameMonitorsNumber = monitors % programmers;
        return noNameMonitorsNumber;
    }
}