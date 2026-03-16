package ru.vasko1300.CoreModules;

public class K1_2_12_calcCircleRadius {
    public static void main(String[] args) {
        double area = 10;
        calcCircleRadius(area);
    }

    public static void calcCircleRadius(double area) {
        double radius = Math.sqrt(area / Math.PI);
        System.out.printf("Радиус окружности с площадью %.0f составляет %.3f", area, radius);
    }
}
