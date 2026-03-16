package ru.vasko1300.BasicModules;

public class K1_6_3_ReturnMinOfTwo {
    public static void main(String[] args){
        int a = 7;
        int b = 3;
        int c = 13;
        int d = 17;
        System.out.println(getMinFromFour(a, b, c, d));
    }
    public static int getMinFromFour(int x, int y, int m, int n){
        return getMinFromTwo(getMinFromTwo(x, y), getMinFromTwo(m, n));
    }
    public static int getMinFromTwo(int x, int y){
        if (x <= y){
            return x;
        }
        return y;
    }
}
