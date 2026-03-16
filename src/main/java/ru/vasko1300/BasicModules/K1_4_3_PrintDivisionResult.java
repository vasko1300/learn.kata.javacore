package ru.vasko1300.BasicModules;

public class K1_4_3_PrintDivisionResult {
    public static void main(String[] args){
        double a = 5.50;
        double b = 2.25;

        printDivisionResult(a, b);
    }
    public static void printDivisionResult(double x, double y) {
        if (y == 0){
            System.out.println("Делить на ноль нельзя");
            return;
        }
        double result = x / y;
        System.out.println(result);
    }
}
