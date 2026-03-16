package ru.vasko1300.BasicModules;

public class K1_4_1_BoxVolumeCalculator_2 {
    public static void main(String[] args) {
        K1_4_1_BoxVolumeCalculator_2 newBox = new K1_4_1_BoxVolumeCalculator_2();
        int width = 10;
        int height = 20;
        int depth = 30;

        int volume = newBox.getVolume(width, height, depth);

        System.out.println("The volume of the box: " + volume);
    }
    static int getVolume(int a, int b, int c){
        return (a * b * c);
    }
}
