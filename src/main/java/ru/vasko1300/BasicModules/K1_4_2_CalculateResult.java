package ru.vasko1300.BasicModules;

public class K1_4_2_CalculateResult {
    public static void main(String[] args){
        double a = 17.6;
        double b = -29.7;
        int c = 120;
        int d = 55;
        calculateResult(a, b);
        calculateResult(c, d);
    }
    static void calculateResult(double x, double y) {
        double resultm = x * y;
        System.out.println(resultm);
    }
    static void calculateResult(int x, int y) {
        if (y == 0){
            System.out.println("Делить на ноль нельзя");
            return;
        }
        double resultd = (double) x / y;
        System.out.println(resultd);
    }
}