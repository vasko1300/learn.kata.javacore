package ru.vasko1300.BasicModules;

public class K1_4_1_VariableNumberOfParemeters {
    public static void main(String[] args){
        double variable = getMaxValue(5.3, 39.6, -4);
        System.out.println(variable);
    }
    public static double getMaxValue(double... values) {
        double largest = Double.MIN_VALUE;
        for(double v : values) {
            if (v > largest) {
                largest = v;
            }
        }
        return largest;
    }
}
