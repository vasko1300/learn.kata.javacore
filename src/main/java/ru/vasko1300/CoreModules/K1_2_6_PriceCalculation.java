package ru.vasko1300.CoreModules;

public class K1_2_6_PriceCalculation {
    public static void main(String[] args) {
        double price = 2;
        int count = 5;
        K1_2_6_PriceCalculation pc = new K1_2_6_PriceCalculation();
        System.out.println(pc.priceCalculation(price, count));
    }
    public double priceCalculation(double price, int count) {
        double orderAmount = price * count;
        return orderAmount;
    }
}
