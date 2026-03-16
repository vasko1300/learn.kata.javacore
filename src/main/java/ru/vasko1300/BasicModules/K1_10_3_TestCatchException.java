package ru.vasko1300.BasicModules;

public class K1_10_3_TestCatchException {
    public static void main(String[] args){
        int x = 30;
        int y = 0;
        testCathException(x, y);
    }
    static void testCathException(int a, int b){
        try {
            System.out.println(a/b);
        } catch (ArithmeticException e) {
            System.err.println("На 0 делить нельзя");
        }
    }
}
